import java.util.ArrayList;
import java.util.Scanner;
public class DSSach {
    private ArrayList<Sach> danhSachSach = new ArrayList<Sach>();
    public void themSach(Scanner sc) {
        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.print("Chon loai sach: ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap ma sach: ");
        String maSach = sc.nextLine();
        if (timViTriSach(maSach) != -1) {
            System.out.println("Ma sach da ton tai.");
            return;
        }

        System.out.print("Nhap tieu de: ");
        String tieuDe = sc.nextLine();
        System.out.print("Nhap tac gia: ");
        String tacGia = sc.nextLine();
        System.out.print("Nhap nam xuat ban: ");
        int namXuatBan = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap so luong: ");
        int soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap don gia: ");
        double donGia = Double.parseDouble(sc.nextLine());

        if (loai == 1) {
            System.out.print("Nhap tinh trang (moi/cu): ");
            String tinhTrang = sc.nextLine();
            themSach(maSach , tieuDe, tacGia, namXuatBan, soLuong, donGia, tinhTrang);
        } else if (loai == 2) {
            System.out.print("Nhap thue: ");
            double thue = Double.parseDouble(sc.nextLine());
            themSach(maSach, tieuDe, tacGia,namXuatBan, soLuong, donGia, thue);
        } else {
            System.out.println("Loai sach khong hop le.");
            return;
        }

        System.out.println("Da them sach.");
    }
    public void themSach(Sach sach){
        if (timViTriSach(sach.getMaSach()) !=-1){
            System.out.println("Ma sach tontai");}
        else{
        danhSachSach.add(sach);
       } 
    }
    public void themSach (String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong, double donGia, double thue){
        themSach(new SachThamKhao(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia, thue));
    }
    public void themSach(String maSach , String tieuDe, String tacGia, int namXuatBan, int soLuong, double donGia, String tinhTrangMoiCu){
        themSach(new SachGiaoKhoa(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia, tinhTrangMoiCu));     
    }
    private int timViTriSach(String maSach) {
        for (int i = 0; i < danhSachSach.size(); i++) {
            if (danhSachSach.get(i).getMaSach().equalsIgnoreCase(maSach)) {
                return i;
            }
        }
        return -1;
    }

    public void hienThiSach() {
        if (danhSachSach.isEmpty()) {
            System.out.println("Danh sach sach dang rong.");
            return;
        }

        int i;
        Sach sach;
        for (i = 0; i < danhSachSach.size(); i++) {
            sach = danhSachSach.get(i);
            sach.hienThiThongTin();
            System.out.println("Thanh tien: " + sach.tinhThanhTien());
        }
    }

    public void xoaSach(Scanner sc) {
        System.out.print("Nhap ma sach can xoa: ");
        int viTri = timViTriSach(sc.nextLine());
        if (viTri == -1) {
            System.out.println("Khong tim thay sach.");
            return;
        }

        danhSachSach.remove(viTri);
        System.out.println("Da xoa sach.");
    }

    public void capNhatSach(Scanner sc) {
        System.out.print("Nhap ma sach can cap nhat: ");
        int viTri = timViTriSach(sc.nextLine());
        if (viTri == -1) {
            System.out.println("Khong tim thay sach.");
            return;
        }

        Sach sach = danhSachSach.get(viTri);
        System.out.print("Nhap tieu de moi: ");
        String tieuDe = sc.nextLine();
        System.out.print("Nhap tac gia moi: ");
        String tacGia = sc.nextLine();
        System.out.print("Nhap nam xuat ban moi: ");
        int namXuatBan = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap so luong moi: ");
        int soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap don gia moi: ");
        double donGia = Double.parseDouble(sc.nextLine());

        if (sach instanceof SachGiaoKhoa) {
            System.out.print("Nhap tinh trang moi (moi/cu): ");
            String tinhTrang = sc.nextLine();
            ((SachGiaoKhoa) sach).setTinhTrang(tinhTrang);
        } else if (sach instanceof SachThamKhao) {
            System.out.print("Nhap thue moi: ");
            double thue = Double.parseDouble(sc.nextLine());
            ((SachThamKhao) sach).setThue(thue);
        }

        sach.setTieuDe(tieuDe);
        sach.setTacGia(tacGia);
        sach.setNamXuatBan(namXuatBan);
        sach.setSoLuong(soLuong);
        sach.setDonGia(donGia);
        System.out.println("Da cap nhat sach.");
    }

    public void thongKeTheoLoai() {
        int soSachGiaoKhoa = 0;
        int soSachThamKhao = 0;
        int tongSoLuongGiaoKhoa = 0;
        int tongSoLuongThamKhao = 0;

        int i;
        Sach sach;
        for (i = 0; i < danhSachSach.size(); i++) {
            sach = danhSachSach.get(i);
            if (sach instanceof SachGiaoKhoa) {
                soSachGiaoKhoa++;
                tongSoLuongGiaoKhoa += sach.getSoLuong();
            } else if (sach instanceof SachThamKhao) {
                soSachThamKhao++;
                tongSoLuongThamKhao += sach.getSoLuong();
            }
        }

        System.out.println("Sach giao khoa: " + soSachGiaoKhoa
                + " dau sach, " + tongSoLuongGiaoKhoa + " cuon");
        System.out.println("Sach tham khao: " + soSachThamKhao
                + " dau sach, " + tongSoLuongThamKhao + " cuon");
    }
    public double tinhTongTien(){
        double tong=0;
        for (Sach s : danhSachSach){
            tong+=s.tinhThanhTien();
        }
        return tong;
    }
    public void menu() {
        Scanner sc = new Scanner(System.in);
        int chon;

        do {
            System.out.println("\n1. Them sach");
            System.out.println("2. Hien thi sach");
            System.out.println("3. Xoa sach");
            System.out.println("4. Cap nhat sach");
            System.out.println("5. Thong ke theo loai");
            System.out.println("6. Tong tien");
            System.out.println("7. Thoat");     
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    themSach(sc);
                    break;
                case 2:
                    hienThiSach();
                    break;
                case 3:
                    xoaSach(sc);
                    break;
                case 4:
                    capNhatSach(sc);
                    break;
                case 5:
                    thongKeTheoLoai();
                    break;
                case 6:
                    System.out.println("Tong tien tat ca sach: " + tinhTongTien()); 
                    break;
                case 7:
                    System.out.println("Thoat");
                    break;
            }
        } while (chon != 7);
    }

}
