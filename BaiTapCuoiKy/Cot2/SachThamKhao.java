public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,int soLuong, double donGia, double thue) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia);
        this.thue = thue;
    }

    public double getThue(){ 
        return thue;
        }

    public void setThue(double thue){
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
}
