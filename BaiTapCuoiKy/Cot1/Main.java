public class Main {
    public static void main(String[] args) {
        Sach s1 = new Sach("S01", "Lap trinh Java", "Giao duc", 2023, 10, 85000);

        Sach s2 = new Sach();
        s2.setMaSach("S02");
        s2.setTenSach("Cau truc du lieu");
        s2.setNhaXuatBan("NXB Kim Dong");
        s2.setNamXuatBan(2021);
        s2.setSoLuong(-5);
        s2.setDonGia(120000);

        System.out.println("Thong tin sach");
        s1.xuatTtin();
        System.out.println("Thanh tien : " + s1.thanhTien());
        System.out.println("Hop le s1: " +s1.hopLe());
        s2.xuatTtin();
        if (s2.hopLe()) {
            System.out.println("Thanh tien : " + s2.thanhTien());
        }
        else {
            System.out.println("Gia tri nhap vao khong hop le");
        }
    }
}
