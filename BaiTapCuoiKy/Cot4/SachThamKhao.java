public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        int soLuong, double donGia, double thue) throws SachException {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) throws SachException {
        if (thue < 0) {
            throw new SachException("Thue khong duoc am: " + thue);
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return "Tham khao " + super.toString() + " | Thue: " + thue + " | Thanh tien: " + tinhThanhTien();
    }

    @Override
    public String toFile() {
        return "TK;" + super.toFile() + ";" + thue;
    }
}
