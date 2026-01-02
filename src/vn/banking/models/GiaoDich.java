package vn.banking.models;

import java.time.LocalDateTime;
import java.util.UUID;
import vn.banking.utils.Formatter; 

public class GiaoDich {
    private String maGiaoDich; 
    private LocalDateTime thoiGian;
    private LoaiGiaoDich loaiGiaoDich;
    private double soTien;
    private String noiDung;

    public GiaoDich(LoaiGiaoDich loaiGiaoDich, double soTien, String noiDung) {
        this.maGiaoDich = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.thoiGian = LocalDateTime.now();
        
        setLoaiGiaoDich(loaiGiaoDich);
        setSoTien(soTien);
        setNoiDung(noiDung);
    }
    public GiaoDich(String maGiaoDich, LocalDateTime thoiGian, LoaiGiaoDich loaiGiaoDich, double soTien, String noiDung) {
        this.maGiaoDich = maGiaoDich;
        this.thoiGian = thoiGian;
        this.loaiGiaoDich = loaiGiaoDich;
        this.soTien = soTien;
        this.noiDung = noiDung;
    }

    // --- Getters & Setters ---
    public String getMaGiaoDich() { return maGiaoDich; }
    
    public LocalDateTime getThoiGian() { return thoiGian; }
    
    public LoaiGiaoDich getLoaiGiaoDich() { return loaiGiaoDich; }
    public void setLoaiGiaoDich(LoaiGiaoDich loaiGiaoDich) {
        if (loaiGiaoDich == null) throw new IllegalArgumentException("Loại giao dịch không hợp lệ");
        this.loaiGiaoDich = loaiGiaoDich;
    }

    public double getSoTien() { return soTien; }
    public void setSoTien(double soTien) {
        if (soTien <= 0) throw new IllegalArgumentException("Số tiền phải lớn hơn 0");
        this.soTien = soTien;
    }

    public String getNoiDung() { return noiDung; }
    public void setNoiDung(String noiDung) {
        if (noiDung == null || noiDung.isEmpty()) this.noiDung = "Không có nội dung";
        else this.noiDung = noiDung;
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-20s | %-15s | %15s | %s",
                maGiaoDich,
                Formatter.formatNgayGio(thoiGian),
                loaiGiaoDich,
                Formatter.formatTien(soTien),
                noiDung);
    }
}