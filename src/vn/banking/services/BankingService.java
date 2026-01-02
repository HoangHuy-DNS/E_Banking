package vn.banking.services;

import java.util.ArrayList;
import java.util.List;
import vn.banking.models.TaiKhoan;
import vn.banking.models.TaiKhoanThanhToan;
import vn.banking.utils.Formatter;

public class BankingService {
    private List<TaiKhoan> danhSachTaiKhoan;

    public BankingService() {
        this.danhSachTaiKhoan = new ArrayList<>();
    }

   
    private TaiKhoan timTaiKhoan(String soTK) {
        for (TaiKhoan tk : danhSachTaiKhoan) {
            if (tk.getSoTaiKhoan().equalsIgnoreCase(soTK)) {
                return tk;
            }
        }
        return null;
    }

    // 1. TẠO TÀI KHOẢN
    public boolean taoTaiKhoan(TaiKhoan tk) {
        if (tk == null) return false;
        // Kiểm tra trùng số TK
        if (timTaiKhoan(tk.getSoTaiKhoan()) != null) {
            System.out.println("Số tài khoản đã tồn tại: " + tk.getSoTaiKhoan());
            return false;
        }
        danhSachTaiKhoan.add(tk);
        System.out.println("Tạo tài khoản thành công: " + tk.getSoTaiKhoan());
        return true;
    }

    // 2. NẠP TIỀN
    public boolean napTien(String soTK, double soTien) {
        TaiKhoan tk = timTaiKhoan(soTK);
        if (tk == null) {
            System.out.println("Không tìm thấy tài khoản: " + soTK);
            return false;
        }
        // Gọi thẳng vào Model để xử lý
        return tk.napTien(soTien);
    }

    // 3. RÚT TIỀN 
    public boolean rutTien(String soTK, double soTien) {
        TaiKhoan tk = timTaiKhoan(soTK);
        if (tk == null) {
            System.out.println("Không tìm thấy tài khoản: " + soTK);
            return false;
        }
       
        return tk.rutTien(soTien);
    }

    // 4. CHUYỂN KHOẢN
    public boolean chuyenKhoan(String fromTK, String toTK, double soTien) {
        TaiKhoan nguoiGui = timTaiKhoan(fromTK);
        TaiKhoan nguoiNhan = timTaiKhoan(toTK);

        if (nguoiGui == null || nguoiNhan == null) {
            System.out.println("Tài khoản người gửi hoặc người nhận không tồn tại.");
            return false;
        }

        if (nguoiGui.getSoTaiKhoan().equalsIgnoreCase(nguoiNhan.getSoTaiKhoan())) {
             System.out.println("Không thể chuyển tiền cho chính mình.");
             return false;
        }

        // Logic Chuyển khoản:
        // Bước 1: Trừ tiền người gửi trước.
        // Lưu ý: Gọi rutTien sẽ tự động check thấu chi và ghi log lịch sử.
        System.out.println("--- Đang xử lý chuyển khoản từ " + fromTK + " đến " + toTK + " ---");
        boolean rutThanhCong = nguoiGui.rutTien(soTien);

        if (rutThanhCong) {
            // Bước 2: Nếu trừ thành công -> Cộng tiền người nhận
            nguoiNhan.napTien(soTien);
            System.out.println("CHUYỂN KHOẢN THÀNH CÔNG!");
            return true;
        } else {
            System.out.println("Chuyển khoản thất bại (Số dư không đủ hoặc lỗi tài khoản).");
            return false;
        }
    }
    
    // 5. IN DANH SÁCH TÀI KHOẢN
    public void inDanhSachTaiKhoan() {
        System.out.println("\n=== DANH SÁCH TÀI KHOẢN NGÂN HÀNG ===");
        System.out.printf("| %-15s | %-20s | %-15s | %-15s |\n", "SỐ TK", "CHỦ TÀI KHOẢN", "SỐ DƯ", "LOẠI TK");
        System.out.println("---------------------------------------------------------------------------");
        for (TaiKhoan tk : danhSachTaiKhoan) {
            String loai = (tk instanceof TaiKhoanThanhToan) ? "Thanh Toán" : "Tiết Kiệm";
            System.out.printf("| %-15s | %-20s | %15s | %-15s |\n", 
                    tk.getSoTaiKhoan(), 
                    tk.getTenChuTaiKhoan(), 
                    Formatter.formatTien(tk.getSoDu()), 
                    loai);
        }
        System.out.println("---------------------------------------------------------------------------\n");
    }
    
    // 6. TÍNH TỔNG TÀI SẢN NGÂN HÀNG (Stream API)
    public double tinhTongTaiSanNganHang() {
        return danhSachTaiKhoan.stream()
                .mapToDouble(TaiKhoan::getSoDu)
                .sum();
    }
    
    // 7. XUẤT SAO KÊ
    public void xuatSaoKe(String soTK) {
        TaiKhoan tk = timTaiKhoan(soTK);
        if (tk != null) {
            tk.inSaoKe();
        } else {
            System.out.println("Không tìm thấy tài khoản.");
        }
    }
}