class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia,
            int namXuatBan, int soLuong, double donGia, String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia);
        setTinhTrang(tinhTrang);
    }
    public String getTinhTrang() {
        return tinhTrang;
    }
    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang != null
                && (tinhTrang.equalsIgnoreCase("moi") || tinhTrang.equalsIgnoreCase("cu"))) {
            this.tinhTrang = tinhTrang;
        }
        else {
            System.out.println("Tinh trang phai la moi hoac cu");
        }
    }
    public double tinhThanhTien() {
        if (tinhTrang == null) {
            return 0;
        }

        double thanhTien;
        if (tinhTrang.equalsIgnoreCase("moi")) {
            thanhTien = getSoLuong()*getDonGia();
        }
        else {
            thanhTien = getSoLuong()*getDonGia()*0.5;
        }
        return thanhTien;
    }
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Loai sach: Giao khoa");
        System.out.println("Tinh trang: " + tinhTrang);
    }
}
