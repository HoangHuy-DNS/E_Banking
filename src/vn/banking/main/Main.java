package vn.banking.main;

import java.time.LocalDate;
import vn.banking.models.*;
import vn.banking.services.BankingService;
import vn.banking.utils.Formatter;

public class Main {
    public static void main(String[] args) {
        BankingService bank = new BankingService();

        System.out.println("========== KHỞI TẠO HỆ THỐNG ==========");
        
        // 1. Tạo TK Thanh Toán (Có thấu chi 5tr)
        TaiKhoan tk1 = new TaiKhoanThanhToan("1111", "Nguyen Van A", 5000000, 1000);
        
        // 2. Tạo TK Tiết Kiệm (Gửi 100tr, lãi 6%, kỳ hạn 12 tháng, gửi từ năm ngoái)
        // Giả sử gửi từ 01/01/2023
        TaiKhoan tk2 = new TaiKhoanTietKiem("2222", "Tran Thi B", 100000000, 12, 0.06, LocalDate.of(2023, 1, 1));

        bank.taoTaiKhoan(tk1);
        bank.taoTaiKhoan(tk2);
        
        bank.inDanhSachTaiKhoan();

        System.out.println("========== TEST GIAO DỊCH ==========");

        // Test 1: Nạp tiền
        bank.napTien("1111", 2000000); // TK1 có: 50k + 2tr = 2.050.000

        // Test 2: Rút quá số dư nhưng trong hạn mức thấu chi
        // TK1 có 2.05tr. Rút 5tr. (Thiếu 2.95tr -> Lấy từ thấu chi 5tr -> OK)
        bank.rutTien("1111", 5000000); 

        // Test 3: Chuyển khoản (TK1 đang âm tiền vẫn chuyển được nếu còn hạn mức)
        // TK1 (đang âm) chuyển cho TK2
        // Hạn mức còn lại khoảng 2tr. Chuyển 1tr -> OK.
        bank.chuyenKhoan("1111", "2222", 1000000);

        // Test 4: Rút Tiết Kiệm (Rút 1 ít -> Fail)
        bank.rutTien("2222", 500000);
        
        // Test 5: Tất toán Tiết Kiệm (Đúng hạn)
        bank.rutTien("2222", 100000000 + 1000000); // Rút gốc + tiền chuyển khoản ở trên

        System.out.println("\n========== TỔNG KẾT & SAO KÊ ==========");
        
        System.out.println("Tổng tài sản ngân hàng: " + Formatter.formatTien(bank.tinhTongTaiSanNganHang()));
        
        // In sao kê để kiểm tra lịch sử
        bank.xuatSaoKe("1111");
        bank.xuatSaoKe("2222");
    }
}