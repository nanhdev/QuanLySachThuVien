public class Main {
    public static void main(String[] args) {
        DSSach ds = new DSSach();

        try {
            ds.them(new SachGiaoKhoa("GK01", "Toan 12", "Giao duc", 2022, 10, 20000, "moi"));
            ds.them(new SachGiaoKhoa("GK02", "Van 12", "Kim Dong", 2021, 5, 25000, "cu"));
            ds.them(new SachThamKhao("TK01", "Lap trinh Java", "Giao duc", 2023, 3, 80000, 5000));
            ds.them(new SachThamKhao("TK02", "Cau truc du lieu", "Thanh Nien", 2020, 2, 120000, 8000));

            System.out.println("Danh sach sach");
            ds.hienThi();

            System.out.println("Thong ke");
            ds.thongKe();
            System.out.println("Trung binh don gia sach tham khao: " + ds.trungBinhDonGiaThamKhao());

            System.out.println("Sach giao khoa cua NXB Giao duc");
            ds.xuatGiaoKhoaTheoNXB("Giao duc");

            System.out.println("Tim / Sua / Xoa");
            System.out.println("Tim TK01: " + ds.timKiem("TK01"));
            ds.sua("GK01", "Toan 12 nang cao", 2023, 12, 22000);
            ds.xoa("TK02");
            ds.hienThi();
        } catch (SachException e) {
            System.out.println("Loi: " + e.getMessage());
        }

        System.out.println("Kiem tra ngoai le");
        try {
            ds.them(new SachGiaoKhoa("GK03", "Ly 12", "Giao duc", 2090, 5, 20000, "moi"));
        } catch (SachException e) {
            System.out.println("Loi: " + e.getMessage());
        }

        try {
            ds.them(new SachThamKhao("TK03", "Python", "Giao duc", 2022, 0, 90000, 0));
        } catch (SachException e) {
            System.out.println("Loi: " + e.getMessage());
        }

        try {
            ds.timKiem("XX99");
        } catch (SachException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}
