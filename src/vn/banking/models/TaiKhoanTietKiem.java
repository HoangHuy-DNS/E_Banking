package vn.banking.models;

import java.time.LocalDate;
import vn.banking.utils.Formatter;

public class TaiKhoanTietKiem extends TaiKhoan {
    private int kyHan;     
    private double laiSuat; 
    private LocalDate ngayGui;

    public TaiKhoanTietKiem(String soTaiKhoan, String tenChuTaiKhoan, double soDu, int kyHan, double laiSuat, LocalDate ngayGui) {
        super(soTaiKhoan, tenChuTaiKhoan); 
        this.soDu = soDu; // Set số dư ban đầu
        this.kyHan = kyHan;
        this.laiSuat = laiSuat;
        this.ngayGui = ngayGui;
    }

    @Override
    public boolean rutTien(double soTien) {
        // 1. Kiểm tra: Tiết kiệm phải rút toàn bộ (Tất toán)
        // So sánh soTien với soDu (dùng sai số nhỏ vì double không tuyệt đối)
        if (Math.abs(soTien - soDu) > 0.001) { 
            System.out.println("Tài khoản tiết kiệm không được rút lẻ. Vui lòng tất toán toàn bộ: " + Formatter.formatTien(soDu));
            return false;
        }

        LocalDate homNay = LocalDate.now();
        LocalDate ngayDaoHan = ngayGui.plusMonths(kyHan); // Tự động tính ngày đáo hạn
        
        double thucNhan = 0;
        String noiDung = "";

        // 2. Kiểm tra ngày đáo hạn
        if (homNay.isBefore(ngayDaoHan)) {
            // TRƯỜNG HỢP 1: RÚT TRƯỚC HẠN
            // Chỉ nhận tiền gốc, lãi = 0 (hoặc lãi không kỳ hạn rất thấp, ở đây cho = 0 cho dễ)
            thucNhan = soDu;
            noiDung = "Tất toán trước hạn (Mất lãi). Gốc: " + Formatter.formatTien(soDu);
        } else {
            // TRƯỜNG HỢP 2: ĐÚNG HẠN HOẶC QUÁ HẠN
            // Công thức lãi: Vốn * LãiSuatNam / 12 * SoThangGui
            double tienLai = soDu * (laiSuat / 12) * kyHan;
            thucNhan = soDu + tienLai;
            noiDung = "Tất toán đúng hạn. Gốc: " + Formatter.formatTien(soDu) + " -- Lãi: " + Formatter.formatTien(tienLai);
        }

        this.soDu = 0; 
        
    
        GiaoDich gd = new GiaoDich(LoaiGiaoDich.RUT_TIEN, thucNhan, noiDung);
        this.lichSuGiaoDich.add(gd);

        System.out.println(noiDung);
        System.out.println("   Tổng nhận: " + Formatter.formatTien(thucNhan));
        return true;
    }


    public int getKyHan() { return kyHan; }
    public void setKyHan(int kyHan) { this.kyHan = kyHan; }

    public double getLaiSuat() { return laiSuat; }
    public void setLaiSuat(double laiSuat) { this.laiSuat = laiSuat; }

    public LocalDate getNgayGui() { return ngayGui; }
    public void setNgayGui(LocalDate ngayGui) { this.ngayGui = ngayGui; }
}