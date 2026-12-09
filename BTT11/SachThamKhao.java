class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tieuDe, String tacGia,
            int namXuatBan, int soLuong, double donGia, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia);
        setThue(thue);
    }
    public double getThue() {
        return thue;
    }
    public void setThue(double thue) {
        if (thue >= 0) {
            this.thue = thue;
        }
        else {
            System.out.println("Thue khong hop le");
        }
    }
    public double tinhThanhTien() {
        double thanhTien = getSoLuong()*getDonGia() + thue;
        return thanhTien;
    }
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Loai sach: Tham khao");
        System.out.println("Thue: " + thue);
    }
}
