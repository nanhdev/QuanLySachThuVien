import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Sach> ds = new ArrayList<>();
        ds.add(new SachGiaoKhoa("GK01", "Toan 12", "Giao duc", 2022, 10, 20000, "moi"));
        ds.add(new SachGiaoKhoa("GK02", "Van 12", "Kim Dong", 2021, 5, 25000, "cu"));
        ds.add(new SachThamKhao("TK01", "Lap trinh Java", "Giao duc", 2023, 3, 80000, 5000));
        ds.add(new SachThamKhao("TK02", "Cau truc du lieu", "Thanh Nien", 2020, 2, 120000, 8000));

        System.out.println(" Danh sach sach ");
        for (Sach s : ds) {
            System.out.println(s);
        }
        
        double tong = 0;
        double tongSGK = 0;
        double tongSTK = 0;
        Sach maxSach = ds.get(0);

        for (Sach s : ds) {
            double tien = s.tinhThanhTien();
            tong = tong + tien;
            if (s instanceof SachGiaoKhoa) {
                tongSGK = tongSGK + tien;
            } else if (s instanceof SachThamKhao) {
                tongSTK = tongSTK + tien;
            }
            if (tien > maxSach.tinhThanhTien()) {
                maxSach = s;
            }
        }

        System.out.println("Tong tien tat ca sach: " + tong);
        System.out.println("Tong tien sach giao khoa: " + tongSGK);
        System.out.println("Tong tien sach tham khao: " + tongSTK);
        System.out.println("Sach co thanh tien cao nhat: " + maxSach);
        System.out.println("Thanh tien sach cao nhat sau giam 10%: " + maxSach.tinhThanhTien(10));
    }
}
