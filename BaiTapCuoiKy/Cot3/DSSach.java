import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    private Sach tim(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }

    public void them(Sach s) throws SachException {
        if (tim(s.getMaSach()) != null) {
            throw new SachException("Ma sach da ton tai: " + s.getMaSach());
        }
        ds.add(s);
    }

    public Sach timKiem(String maSach) throws SachException {
        Sach s = tim(maSach);
        if (s == null) {
            throw new SachException("Khong tim thay sach co ma: " + maSach);
        }
        return s;
    }

    public void sua(String maSach, String tenMoi, int namMoi, int soLuongMoi, double donGiaMoi) throws SachException {
        Sach s = timKiem(maSach);
        s.setNamXuatBan(namMoi);
        s.setSoLuong(soLuongMoi);
        s.setDonGia(donGiaMoi);
        s.setTenSach(tenMoi);
    }

    public void xoa(String maSach) throws SachException {
        Sach s = timKiem(maSach);
        ds.remove(s);
    }

    public void hienThi() {
        for (Sach s : ds) {
            System.out.println(s);
        }
    }
    
    public void thongKe() {
        double tongSGK = 0;
        double tongSTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK = tongSGK + s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK = tongSTK + s.tinhThanhTien();
            }
        }
        double tong = tongSGK + tongSTK;
        System.out.println("Tong tien sach giao khoa: " + tongSGK);
        System.out.println("Tong tien sach tham khao: " + tongSTK);
        System.out.println("Tong tien tat ca sach: " + tong);
    }

    public double trungBinhDonGiaThamKhao() throws SachException {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong = tong + s.getDonGia();
                dem = dem + 1;
            }
        }
        if (dem == 0) {
            throw new SachException("Chua co sach tham khao nao.");
        }
        return tong / dem;
    }

    public void xuatGiaoKhoaTheoNXB(String nxb) throws SachException {
        boolean coSach = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                coSach = true;
            }
        }
        if (!coSach) {
            throw new SachException("Khong co sach giao khoa cua NXB: " + nxb);
        }
    }
}
