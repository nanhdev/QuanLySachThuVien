import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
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

    public void ghiFile(String tenFile) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile));
        for (Sach s : ds) {
            bw.write(s.toFile());
            bw.newLine();
        }
        bw.close();
    }

    public void docFile(String tenFile) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(tenFile));
        ds.clear();
        String dong;
        while ((dong = br.readLine()) != null) {
            try {
                String[] parts = dong.split(";");
                if (parts.length != 8) {
                    System.out.println("Dong sai dinh dang: " + dong);
                    continue;
                }
                String loai = parts[0];
                String ma = parts[1];
                String ten = parts[2];
                String nxb = parts[3];
                int nam = Integer.parseInt(parts[4]);
                int soLuong = Integer.parseInt(parts[5]);
                double donGia = Double.parseDouble(parts[6]);

                if (loai.equals("GK")) {
                    String tinhTrang = parts[7];
                    them(new SachGiaoKhoa(ma, ten, nxb, nam, soLuong, donGia, tinhTrang));
                } else if (loai.equals("TK")) {
                    double thue = Double.parseDouble(parts[7]);
                    them(new SachThamKhao(ma, ten, nxb, nam, soLuong, donGia, thue));
                } else {
                    System.out.println("Loai sach khong hop le: " + loai);
                }
            } catch (SachException e) {
                System.out.println("Bo qua dong loi: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Bo qua dong sai kieu so: " + dong);
            }
        }
        br.close();
        System.out.println("Da doc xong file " + tenFile);
    }
}
