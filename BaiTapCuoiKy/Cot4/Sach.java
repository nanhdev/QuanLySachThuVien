public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private int soLuong;
    private double donGia;

    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan, int soLuong, double donGia)
            throws SachException {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
        setDonGia(donGia);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) throws SachException {
        if (namXuatBan < 1900 || namXuatBan > 2026) {
            throw new SachException("Nam xuat ban khong hop le: " + namXuatBan);
        }
        this.namXuatBan = namXuatBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) throws SachException {
        if (soLuong <= 0) {
            throw new SachException("So luong phai lon hon 0: " + soLuong);
        }
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) throws SachException {
        if (donGia <= 0) {
            throw new SachException("Don gia phai lon hon 0: " + donGia);
        }
        this.donGia = donGia;
    }

    @Override
    public String toString() {
        return "Ma: " + maSach + " | Ten: " + tenSach + " | NXB: " + nhaXuatBan
                + " | Nam: " + namXuatBan + " | SL: " + soLuong + " | Don gia: " + donGia;
    }

    public String toFile() {
        return maSach + ";" + tenSach + ";" + nhaXuatBan + ";" + namXuatBan + ";" + soLuong + ";" + donGia;
    }
}
