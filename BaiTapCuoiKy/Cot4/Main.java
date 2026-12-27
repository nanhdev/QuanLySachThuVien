import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        String tenFile = "SACH.TXT";
        int chon = -1;

        do {
            System.out.println("QUAN LY THU VIEN");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Sua sach");
            System.out.println("4. Xoa sach");
            System.out.println("5. Tim kiem sach");
            System.out.println("6. Hien thi danh sach");
            System.out.println("7. Thong ke tong tien");
            System.out.println("8. Trung binh don gia sach tham khao");
            System.out.println("9. Xuat sach giao khoa theo NXB");
            System.out.println("10. Ghi file SACH.TXT");
            System.out.println("11. Doc file SACH.TXT");
            System.out.println("0. Thoat");

            try {
                System.out.print("Chon chuc nang: ");
                chon = Integer.parseInt(sc.nextLine());

                switch (chon) {
                    case 1:
                        System.out.print("Ma sach: ");
                        String ma1 = sc.nextLine();
                        System.out.print("Ten sach: ");
                        String ten1 = sc.nextLine();
                        System.out.print("Nha xuat ban: ");
                        String nxb1 = sc.nextLine();
                        System.out.print("Nam xuat ban: ");
                        int nam1 = Integer.parseInt(sc.nextLine());
                        System.out.print("So luong: ");
                        int sl1 = Integer.parseInt(sc.nextLine());
                        System.out.print("Don gia: ");
                        double gia1 = Double.parseDouble(sc.nextLine());
                        System.out.print("Tinh trang (moi/cu): ");
                        String tinhTrang = sc.nextLine();
                        ds.them(new SachGiaoKhoa(ma1, ten1, nxb1, nam1, sl1, gia1, tinhTrang));
                        System.out.println("Da them sach giao khoa.");
                        break;
                    case 2:
                        System.out.print("Ma sach: ");
                        String ma2 = sc.nextLine();
                        System.out.print("Ten sach: ");
                        String ten2 = sc.nextLine();
                        System.out.print("Nha xuat ban: ");
                        String nxb2 = sc.nextLine();
                        System.out.print("Nam xuat ban: ");
                        int nam2 = Integer.parseInt(sc.nextLine());
                        System.out.print("So luong: ");
                        int sl2 = Integer.parseInt(sc.nextLine());
                        System.out.print("Don gia: ");
                        double gia2 = Double.parseDouble(sc.nextLine());
                        System.out.print("Thue: ");
                        double thue = Double.parseDouble(sc.nextLine());
                        ds.them(new SachThamKhao(ma2, ten2, nxb2, nam2, sl2, gia2, thue));
                        System.out.println("Da them sach tham khao.");
                        break;
                    case 3:
                        System.out.print("Ma sach can sua: ");
                        String maSua = sc.nextLine();
                        System.out.print("Ten moi: ");
                        String tenMoi = sc.nextLine();
                        System.out.print("Nam XB moi: ");
                        int namMoi = Integer.parseInt(sc.nextLine());
                        System.out.print("So luong moi: ");
                        int slMoi = Integer.parseInt(sc.nextLine());
                        System.out.print("Don gia moi: ");
                        double giaMoi = Double.parseDouble(sc.nextLine());
                        ds.sua(maSua, tenMoi, namMoi, slMoi, giaMoi);
                        System.out.println("Da sua sach.");
                        break;
                    case 4:
                        System.out.print("Ma sach can xoa: ");
                        String maXoa = sc.nextLine();
                        ds.xoa(maXoa);
                        System.out.println("Da xoa sach.");
                        break;
                    case 5:
                        System.out.print("Ma sach can tim: ");
                        String maTim = sc.nextLine();
                        System.out.println(ds.timKiem(maTim));
                        break;
                    case 6:
                        ds.hienThi();
                        break;
                    case 7:
                        ds.thongKe();
                        break;
                    case 8:
                        System.out.println("Trung binh don gia sach tham khao: " + ds.trungBinhDonGiaThamKhao());
                        break;
                    case 9:
                        System.out.print("Nha xuat ban: ");
                        String nxb = sc.nextLine();
                        ds.xuatGiaoKhoaTheoNXB(nxb);
                        break;
                    case 10:
                        ds.ghiFile(tenFile);
                        System.out.println("Da ghi file " + tenFile);
                        break;
                    case 11:
                        ds.docFile(tenFile);
                        break;
                    case 0:
                        System.out.println("Thoat");
                        break;
                    default:
                        System.out.println("Chuc nang khong hop le.");
                        break;
                }
            } catch (SachException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Loi: du lieu phai la so.");
            }
        } while (chon != 0);

        sc.close();
    }
}
