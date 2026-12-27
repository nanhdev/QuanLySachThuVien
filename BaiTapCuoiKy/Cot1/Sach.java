public class Sach {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private int soLuong;
    private double donGia;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, int soLuong, double donGia) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        this.namXuatBan = namXuatBan;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaSach(){
        return maSach;
    }

    public void setMaSach(String maSach){
        this.maSach = maSach;
    }

    public String getTenSach(){
        return tenSach;
    }

    public void setTenSach(String tenSach){
        this.tenSach = tenSach;
    }

    public String getNhaXuatBan(){ 
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan){
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getNamXuatBan(){
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan){
        this.namXuatBan = namXuatBan;
    }

    public int getSoLuong(){
        return soLuong;
    }

    public void setSoLuong(int soLuong){
        this.soLuong = soLuong;
    }

    public double getDonGia(){ 
        return donGia;
    }

    public void setDonGia(double donGia){
        this.donGia = donGia;
    }

    public double thanhTien(){
        return soLuong * donGia;

    }

    public boolean hopLe(){
        return donGia>0 && soLuong>=0 && namXuatBan >0 && namXuatBan<=2026;
    }
    public void xuatTtin(){
        System.out.println("Ma: " + maSach + " | Ten: " + tenSach + " | NXB: " + nhaXuatBan
            + " | Nam: " + namXuatBan + " | SL: " + soLuong + " | Don gia: " + donGia);
            }
}
