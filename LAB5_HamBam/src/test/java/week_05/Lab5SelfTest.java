package week_05;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.cert.X509Certificate;
import javax.swing.table.DefaultTableModel;

/**
 * Kiểm thử tự động toàn bộ chức năng Lab 5 (MD5, SHA, FileHash, X.509, BCrypt và SQL Server).
 */
public class Lab5SelfTest {

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError("FAILED: " + msg);
        }
    }

    public static void main(String[] args) throws Exception {
        // 1. Bảng 5.1: MD5 & SHA trên "abc", "", "abd", tiếng Việt
        String md5Abc = MD5Util.md5("abc");
        assertTrue("900150983cd24fb0d6963f7d28e17f72".equals(md5Abc), "MD5(abc) = " + md5Abc);
        assertTrue("d41d8cd98f00b204e9800998ecf8427e".equals(MD5Util.md5("")), "MD5(\"\")");

        String sha1Abc = SHAUtil.sha1("abc");
        assertTrue("a9993e364706816aba3e25717850c26c9cd0d89d".equals(sha1Abc), "SHA-1(abc)");

        String sha256Abc = SHAUtil.sha256("abc");
        assertTrue("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad".equals(sha256Abc), "SHA-256(abc)");

        String sha512Abc = SHAUtil.sha512("abc");
        assertTrue(sha512Abc.length() == 128 && sha512Abc.startsWith("ddaf35a193617aba"), "SHA-512(abc)");

        String md5Abd = MD5Util.md5("abd");
        assertTrue(!md5Abc.equals(md5Abd), "Avalanche effect abc vs abd");

        String vnText = "An toàn và bảo mật hệ thống thông tin";
        String md5Vn = MD5Util.md5(vnText);
        String sha256Vn = SHAUtil.sha256(vnText);
        System.out.println("[OK] MD5('abc')     = " + md5Abc);
        System.out.println("[OK] MD5('abd')     = " + md5Abd);
        System.out.println("[OK] MD5(VN)        = " + md5Vn);
        System.out.println("[OK] SHA-1('abc')   = " + sha1Abc);
        System.out.println("[OK] SHA-256('abc') = " + sha256Abc);
        System.out.println("[OK] SHA-512('abc') = " + sha512Abc.substring(0, 32) + "... (" + sha512Abc.length() + " hex)");
        System.out.println("[OK] SHA-256(VN)    = " + sha256Vn);

        // 2. Bài 5.3: Kiểm tra toàn vẹn tệp tin
        Path tmpDir = Files.createTempDirectory("lab5_test_");
        Path hopdong = tmpDir.resolve("hopdong.txt");
        String originalContent = "Hợp đồng số 01/2026. Bên A trả cho bên B 10.000.000 đồng.";
        Files.writeString(hopdong, originalContent, StandardCharsets.UTF_8);
        String fileHash = FileHashUtil.sha256(hopdong);
        FileHashUtil.saveHash(hopdong);
        assertTrue(FileHashUtil.verify(hopdong), "Verify original hopdong.txt -> MATCH");
        Files.writeString(hopdong, "Hợp đồng số 01/2026. Bên A trả cho bên B 90.000.000 đồng.", StandardCharsets.UTF_8);
        assertTrue(!FileHashUtil.verify(hopdong), "Verify tampered hopdong.txt -> MISMATCH");
        Files.writeString(hopdong, originalContent, StandardCharsets.UTF_8);
        assertTrue(FileHashUtil.verify(hopdong), "Verify restored hopdong.txt -> MATCH");
        System.out.println("[OK] FileHash MATCH/MISMATCH/MATCH verified, SHA-256=" + fileHash);

        // 3. Bài 5.4: Tạo chứng chỉ X.509 tự ký
        X509Certificate cert = SSLUtil.generate("lab5.local", "HCMUNRE", "Khoa CNTT", "Ho Chi Minh", "Ho Chi Minh", "VN");
        String pem = SSLUtil.toPem(cert);
        String fp = SSLUtil.fingerprint(cert);
        assertTrue(pem.startsWith("-----BEGIN CERTIFICATE-----"), "PEM header");
        assertTrue(fp.length() == 64, "SHA-256 fingerprint 64 hex");
        boolean emptyCnRejected = false;
        try {
            SSLUtil.generate("   ", "O", "OU", "L", "ST", "VN");
        } catch (IllegalArgumentException ex) {
            emptyCnRejected = true;
        }
        assertTrue(emptyCnRejected, "Empty CN rejected");
        System.out.println("[OK] X.509 cert generated: Serial=" + cert.getSerialNumber().toString(16).toUpperCase()
                + ", Fingerprint=" + fp);

        // 4. Bài 5.5: BCrypt
        String h1 = BCryptUtil.hash("MatKhau@123");
        String h2 = BCryptUtil.hash("MatKhau@123");
        assertTrue(!h1.equals(h2), "Two BCrypt hashes must differ (random salt)");
        assertTrue(h1.length() == 60 && h1.startsWith("$2a$12$"), "BCrypt format $2a$12$ len=60");
        assertTrue(BCryptUtil.verify("MatKhau@123", h1), "BCrypt verify true");
        assertTrue(BCryptUtil.verify("MatKhau@123", h2), "BCrypt verify true 2");
        assertTrue(!BCryptUtil.verify("MatKhau@124", h1), "BCrypt verify false");
        boolean shortPwdRejected = false;
        try {
            BCryptUtil.hash("123");
        } catch (IllegalArgumentException ex) {
            shortPwdRejected = true;
        }
        assertTrue(shortPwdRejected, "Short password < 8 rejected");
        System.out.println("[OK] BCrypt hash1=" + h1);
        System.out.println("[OK] BCrypt hash2=" + h2);

        // 5. SQL Server test (if password passed via system property -Dlab5.sql.pass=...)
        String sqlPass = System.getProperty("lab5.sql.pass", "");
        if (!sqlPass.isBlank()) {
            DbConfig.set("127.0.0.1", 14333, "LAB5_HamBam", "lab5_user", sqlPass.toCharArray());
            System.out.println("[OK] SQL: " + DbConfig.test());
            HistoryDao.insertDigest("MD5", "TEXT", null, md5Abc);
            HistoryDao.insertDigest("SHA-256", "TEXT", null, sha256Abc);
            HistoryDao.insertDigest("SHA-256", "FILE", "hopdong.txt", fileHash);
            String certMsg = HistoryDao.tryInsertCertificate(cert);
            assertTrue(certMsg.contains("Đã lưu"), "Insert cert: " + certMsg);
            String user = "sv_" + (System.currentTimeMillis() % 100000);
            UserDao.register(user, "MatKhau@123");
            assertTrue(UserDao.login(user, "MatKhau@123"), "SQL UserDao login true");
            assertTrue(!UserDao.login(user, "MatKhau@124"), "SQL UserDao login false");
            DefaultTableModel model = HistoryDao.loadLatest(10);
            assertTrue(model.getRowCount() >= 3, "HashHistory rows >= 3");
            System.out.println("[OK] SQL HistoryDao & UserDao verified (rows=" + model.getRowCount() + ", user=" + user + ")");
        }

        // Cleanup temp
        Files.deleteIfExists(FileHashUtil.sidecar(hopdong));
        Files.deleteIfExists(hopdong);
        Files.deleteIfExists(tmpDir);
        System.out.println("ALL LAB 5 SELF-TESTS PASSED!");
    }
}
