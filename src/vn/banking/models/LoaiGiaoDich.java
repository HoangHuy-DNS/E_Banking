package vn.banking.models;

public enum LoaiGiaoDich {
    NAP_TIEN("Nạp Tiền"),
    RUT_TIEN("Rút Tiền"),
    CHUYEN_KHOAN("Chuyển Khoản");

    private String moTa;

    private LoaiGiaoDich(String moTa) {
        this.moTa = moTa;
    }

    @Override
    public String toString() {
        return moTa;
    }
}