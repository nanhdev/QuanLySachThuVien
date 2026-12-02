abstract class Sach implements IThanhtien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;
    private double donGia;
    public Sach(String ms, String tieude, String tacgia, int nxb, int soluong, double donGia) {
        this.maSach = ms;
        this.tieuDe = tieude;
        this.tacGia = tacgia;
        setNamXuatBan(nxb);
        setSoLuong(soluong);
        setDonGia(donGia);
    }
    public String getMaSach() {
        return maSach;
    }
    public String getTieuDe(){
        return tieuDe;
    }
    public String getTacGia(){
        return tacGia;
    }
    public int getNamXuatBan(){
        return namXuatBan;
    }
    public int getSoLuong(){
        return soLuong;
    }
    public double getDonGia() {
        return donGia;
    }
    public void setMaSach(String maSach){
        this.maSach = maSach;
    }
    public void setTieuDe(String tieuDe){
        this.tieuDe = tieuDe;
    }
    public void setTacGia(String tacGia){
        this.tacGia= tacGia;
    }
    public void setNamXuatBan(int namXuatBan){
        int namHienTai = 2026;
        if (namXuatBan > 0 && namXuatBan <= namHienTai) {
            this.namXuatBan = namXuatBan;
        }
        else {
            System.out.println("Nam xuat ban khong hop le");
        }
    }
    public void setSoLuong(int soLuong){
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        }
        else {
            System.out.println("So luong khong hop le");
        }
    }
    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        }
        else {
            System.out.println("Don gia khong hop le");
        }
    }
    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Tieu de: " + tieuDe);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("So luong: " + soLuong);
        System.out.println("Don gia: " + donGia);
    }
}
