# LAB 5 – Hàm băm, Chứng chỉ số X.509 và BCrypt

| | |
|---|---|
| Họ và tên | Hà Chí Hân |
| MSSV | 1150080014 |
| Lớp | 11_ĐH_CNPM1 |
| Học phần | An toàn và bảo mật hệ thống thông tin |
| Kênh YouTube | https://www.youtube.com/@chihan0403 |

## Nội dung đã làm

Chương trình Java Swing (Maven, JDK 17) thực hành hàm băm một chiều, kiểm tra toàn vẹn tệp tin, tạo chứng chỉ số X.509 tự ký và băm mật khẩu chậm bằng BCrypt, kết hợp lưu trữ vào Microsoft SQL Server.

| Bài | Form / lớp | Chức năng chính |
|---|---|---|
| Dùng chung | `HashUtil`, `FileTextIO`, `DbConfig`, `HistoryDao` | Băm chuỗi UTF-8 / tệp theo khối 8 KB; đọc-ghi `.txt`; kết nối SQL Server (mật khẩu chỉ giữ trong bộ nhớ) |
| 5.1 | `frm_MD5` + `MD5Util` | Băm MD5 (128 bit = 32 ký tự HEX) và ghi lịch sử vào `dbo.HashHistory` |
| 5.2 | `frm_SHA` + `SHAUtil` | Băm họ SHA: SHA-1 (40 HEX), SHA-256 (64 HEX), SHA-512 (128 HEX) |
| 5.3 | `frm_FileHash` + `FileHashUtil` | Tính SHA-256 tệp, xuất tệp `.sha256` chuẩn `sha256sum`, kiểm tra toàn vẹn (`MATCH` / `MISMATCH`) |
| 5.4 | `frm_SSL` + `SSLUtil` | Tạo chứng chỉ X.509 tự ký (RSA 2048 bit, `SHA256withRSA`, hạn 365 ngày) bằng BouncyCastle, xuất PEM, lưu `dbo.CertificateHistory` |
| 5.5 | `frm_BCrypt` + `BCryptUtil`, `UserDao` | Băm mật khẩu bằng BCrypt (cost 12, salt ngẫu nhiên 128 bit), đăng ký/đăng nhập SQL Server trên `dbo.PasswordUsers` |
| Menu & SQL | `frm_Menu`, `frm_KetNoiSQL`, `frm_LichSu` | Menu chính; cấu hình kết nối SQL Server; xem 50 dòng lịch sử mới nhất |

## Cấu trúc thư mục

```
LAB_AT_BMHTTT_LAB5/
├── README.md
├── .gitignore
├── Lab5_11_ĐH_CNPM1_1150080014_HaChiHan.docx
└── LAB5_HamBam/
    ├── pom.xml                           # JDK 17, mssql-jdbc 12.8.1, bcprov/bcpkix 1.78.1, jbcrypt 0.4
    ├── 03_SQL_SERVER/
    │   ├── 01_TAO_CSDL.sql               # Tạo CSDL LAB5_HamBam và 3 bảng
    │   ├── 02_TAO_TAI_KHOAN.sql          # Tạo login/user lab5_user và cấp quyền SELECT, INSERT
    │   └── 03_Kiem_Tra.sql               # Kiểm tra dữ liệu 3 bảng
    ├── src/main/java/week_05/            # 10 lớp xử lý/DAO + 8 JFrame Form
    └── src/test/java/week_05/
        └── Lab5SelfTest.java             # Kiểm thử tự động toàn bộ bài 5.1 – 5.5 và SQL Server
```

## Hướng dẫn chạy

**Yêu cầu:** JDK 17+, Apache NetBeans 20+ (hoặc Maven 3.9), Microsoft SQL Server Express + SSMS (TCP Port `14333`).

1. Trong SSMS chạy `03_SQL_SERVER/01_TAO_CSDL.sql`.
2. Mở `03_SQL_SERVER/02_TAO_TAI_KHOAN.sql`, thay `<DAT_MAT_KHAU_SQL_CUA_BAN>` bằng mật khẩu bạn chọn rồi chạy.
3. Mở project `LAB5_HamBam` trong NetBeans → **Clean and Build** (`Shift+F11`) → **Run** (`F6`) để mở `frm_Menu`.
4. Bấm **Kết nối SQL Server** (`127.0.0.1`, Port `14333`, Database `LAB5_HamBam`, User `lab5_user`, nhập mật khẩu) → **Test Connection**, sau đó chạy thử các mục 5.1 – 5.5.

## Kết quả kiểm thử (`Lab5SelfTest`)

- `MD5("abc")` = `900150983cd24fb0d6963f7d28e17f72` (32 HEX); `MD5("")` = `d41d8cd98f00b204e9800998ecf8427e`.
- `SHA-1("abc")` = `a9993e364706816aba3e25717850c26c9cd0d89d` (40 HEX).
- `SHA-256("abc")` = `ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad` (64 HEX).
- `SHA-512("abc")` = `ddaf35a193617abacc417349ae204131...` (128 HEX).
- Toàn vẹn tệp `hopdong.txt`: nguyên vẹn → `MATCH`; sửa 1 chữ số → `MISMATCH`; khôi phục → `MATCH`.
- Chứng chỉ X.509 tự ký (`CN=lab5.local`, RSA 2048 bit, `SHA256withRSA`): tạo và tự xác minh thành công, xuất PEM hợp lệ.
- BCrypt (cost 12): băm cùng mật khẩu 2 lần cho 2 chuỗi `$2a$12$...` (60 ký tự) khác nhau; `Verify` đúng/sai chính xác; đăng ký & đăng nhập trên SQL Server thành công.

## Lưu ý bảo mật

- Không lưu mật khẩu SQL Server trong mã nguồn hay tệp cấu hình; `DbConfig` chỉ giữ mật khẩu dạng `char[]` trong bộ nhớ khi chương trình chạy.
- Bảng `dbo.PasswordUsers` chỉ lưu chuỗi BCrypt 60 ký tự, tuyệt đối không lưu mật khẩu gốc.
