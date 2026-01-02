package vn.banking.models;

import java.util.ArrayList;
import java.util.List;
import vn.banking.utils.Formatter;

public abstract class TaiKhoan {
    private final String soTaiKhoan;
    private String tenChuTaiKhoan;
    protected double soDu; 
    protected List<GiaoDich> lichSuGiaoDich; 

    public TaiKhoan(String soTaiKhoan, String tenChuTaiKhoan) {
        if (soTaiKhoan == null || soTaiKhoan.isEmpty()) throw new IllegalArgumentException("Số tài khoản lỗi");
        if (tenChuTaiKhoan == null || tenChuTaiKhoan.isEmpty()) throw new IllegalArgumentException("Tên chủ tài khoản lỗi");
        
        this.soTaiKhoan = soTaiKhoan;
        this.tenChuTaiKhoan = tenChuTaiKhoan;
        this.soDu = 50000;
        this.lichSuGiaoDich = new ArrayList<>(); 
    }

    public String getSoTaiKhoan() { return soTaiKhoan; }
    public String getTenChuTaiKhoan() { return tenChuTaiKhoan; }
    public double getSoDu() { return soDu; }
    public List<GiaoDich> getLichSuGiaoDich() { return lichSuGiaoDich; }

    
    public boolean napTien(double soTien) {
        if (soTien <= 0) {
            System.out.println("Số tiền nạp phải lớn hơn 0");
            return false;
        }
        
       
        this.soDu += soTien;
        
        GiaoDich gd = new GiaoDich(LoaiGiaoDich.NAP_TIEN, soTien, "Nạp tiền tại quầy");
        lichSuGiaoDich.add(gd);
        
        System.out.println("Nạp thành công " + Formatter.formatTien(soTien));
        return true;
    }

    public abstract boolean rutTien(double soTien);

    public void inSaoKe() {
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.println("SAO KÊ TÀI KHOẢN: " + soTaiKhoan + " | CHỦ TK: " + tenChuTaiKhoan.toUpperCase());
        System.out.println("SỐ DƯ HIỆN TẠI: " + Formatter.formatTien(soDu));
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-20s | %-15s | %15s | %s\n", "MÃ GD", "THỜI GIAN", "LOẠI GD", "SỐ TIỀN", "NỘI DUNG");
        System.out.println("-----------------------------------------------------------------------------------------");
        for (GiaoDich gd : lichSuGiaoDich) {
            System.out.println(gd); 
        }
        System.out.println("-----------------------------------------------------------------------------------------");
    }
}