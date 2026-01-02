package vn.banking.models;

import vn.banking.utils.Formatter;

public class TaiKhoanThanhToan extends TaiKhoan {

    private static final double HAN_MUC_DEFAULT = 5000000; 
    private static final double PHI_GD_DEFAULT = 5000;

    private double hanMucThauChi;
    private double phiGiaoDich;

    public TaiKhoanThanhToan(String soTaiKhoan, String tenChuTaiKhoan, double hanMucThauChi, double phiGiaoDich) {
        super(soTaiKhoan, tenChuTaiKhoan);
        this.hanMucThauChi = hanMucThauChi;
        this.phiGiaoDich = phiGiaoDich;
    }

    public TaiKhoanThanhToan(String soTaiKhoan, String tenChuTaiKhoan) {
        super(soTaiKhoan, tenChuTaiKhoan);
        this.hanMucThauChi = HAN_MUC_DEFAULT;
        this.phiGiaoDich = PHI_GD_DEFAULT;
    }

    @Override
    public boolean rutTien(double soTien) {
        if (soTien <= 0) {
            System.out.println("Số tiền rút không hợp lệ!");
            return false;
        }

        double tongTienTru = soTien + phiGiaoDich;

        if (tongTienTru > (soDu + hanMucThauChi)) {
            System.out.println("Số dư không đủ (Vượt quá hạn mức thấu chi)!");
            return false;
        }

        this.soDu -= tongTienTru;

  
        String noiDung = "Rút tiền mặt (Phí: " + Formatter.formatTien(phiGiaoDich) + ")";
        GiaoDich gd = new GiaoDich(LoaiGiaoDich.RUT_TIEN, soTien, noiDung);
        
      
        this.lichSuGiaoDich.add(gd);

        System.out.println("Rút tiền thành công: " + Formatter.formatTien(soTien));
        System.out.println("   (Đã trừ phí: " + Formatter.formatTien(phiGiaoDich) + ")");
        return true;
    }

    public double getHanMucThauChi() { return hanMucThauChi; }
    public void setHanMucThauChi(double hanMucThauChi) {
        this.hanMucThauChi = hanMucThauChi;
    }

    public double getPhiGiaoDich() { return phiGiaoDich; }
    public void setPhiGiaoDich(double phiGiaoDich) {
        this.phiGiaoDich = phiGiaoDich;
    }
}