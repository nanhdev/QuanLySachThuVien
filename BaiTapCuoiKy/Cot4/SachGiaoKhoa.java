public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        int soLuong, double donGia, String tinhTrang) throws SachException {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return tien;
        } else {
            return tien * 0.5;
        }
    }

    @Override
    public String toString() {
        return "Giao khoa " + super.toString() + " | Tinh trang: " + tinhTrang + " | Thanh tien: " + tinhThanhTien();
    }

    @Override
    public String toFile() {
        return "GK;" + super.toFile() + ";" + tinhTrang;
    }
}
