# 🏦 E-Banking Console System

> Hệ thống mô phỏng ngân hàng số trên nền tảng Console, được xây dựng bằng **Java Core** với kiến trúc **Clean Code**.

Dự án này được thiết kế để quản lý tài khoản ngân hàng, xử lý các giao dịch tài chính phức tạp và lưu vết lịch sử giao dịch (Transaction History) theo thời gian thực.

## 🚀 Tính Năng Nổi Bật

### 1. Quản lý Đa dạng Tài khoản (OOP & Polymorphism)
Hệ thống hỗ trợ 2 loại tài khoản với logic nghiệp vụ riêng biệt:
* **Tài khoản Thanh Toán (Checking Account):**
    * Hỗ trợ tính năng **Thấu chi (Overdraft)**: Cho phép rút tiền vượt số dư trong hạn mức quy định.
    * Tự động tính phí giao dịch.
    * Hiển thị "Số dư khả dụng" (Bao gồm cả hạn mức thấu chi).
* **Tài khoản Tiết Kiệm (Savings Account):**
    * Quản lý kỳ hạn và lãi suất.
    * Logic tất toán chặt chẽ: Rút trước hạn (lãi 0%) và Rút đúng hạn (tính lãi kép).
    * Chặn rút tiền lẻ (Bắt buộc tất toán toàn bộ).

### 2. Xử lý Giao dịch (Transaction Processing)
* **Nạp / Rút / Chuyển khoản:** Đảm bảo tính toàn vẹn dữ liệu.
* **Lịch sử giao dịch:** Mọi biến động số dư đều được tự động ghi lại vào `List<GiaoDich>` kèm thời gian thực (`LocalDateTime`) và mã giao dịch duy nhất (`UUID`).

### 3. Báo cáo & Thống kê (Stream API)
* **Sao kê tài khoản:** Xuất dữ liệu dạng bảng (Table Format) chuyên nghiệp.
* **Thống kê:** Tính tổng tài sản toàn hệ thống sử dụng Java Stream API.

## 🛠️ Công Nghệ & Kỹ Thuật

* **Ngôn ngữ:** Java 17
* **Kỹ thuật chính:**
    * **OOP:** Kế thừa (Inheritance), Đa hình (Polymorphism), Trừu tượng (Abstraction), Đóng gói (Encapsulation).
    * **Java Collections:** `List`, `ArrayList` để quản lý dữ liệu.
    * **Java Stream API:** Xử lý, lọc và tính toán dữ liệu.
    * **Java Time API:** `LocalDate`, `LocalDateTime`, `DateTimeFormatter`.
    * **Clean Code:** Tách biệt `Models`, `Services`, `Utils`.

## 📂 Cấu Trúc Dự Án

```text
src/
├── vn/banking/
│   ├── main/
│   │   └── Main.java            # Entry point & Test scenarios
│   ├── models/
│   │   ├── TaiKhoan.java        # Abstract Base Class
│   │   ├── TaiKhoanThanhToan.java
│   │   ├── TaiKhoanTietKiem.java
│   │   ├── GiaoDich.java        # Transaction Entity
│   │   └── LoaiGiaoDich.java    # Enum
│   ├── services/
│   │   └── BankingService.java  # Business Logic Layer
│   └── utils/
│       └── Formatter.java       # Currency & Date Formatting Helper
```
	## 👨‍💻 Tác giả

* **Nguyễn Hoàng Huy**
* Email: hhuynguyen303@gmail.com
* Github: https://github.com/HoangHuy-DNS