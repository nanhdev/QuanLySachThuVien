import java.util.ArrayList;
import java.util.Scanner;
class Sach {
    protected String Masach;
    protected int ngaynhap,thangnhap,namnhap;
    protected double dongia;
    protected int soluong;
    protected String nxb;

    public Sach(){
    }
    public Sach(String Masach, int ngaynhap, int thangnhap, int namnhap,double dongia, int soluong , String nxb ){
        this.Masach = Masach;
        this.ngaynhap = ngaynhap;
        this.thangnhap= thangnhap;
        this.namnhap=namnhap;
        this.dongia = dongia;
        this.soluong = soluong;
        this.nxb = nxb;
    }
    public String getMasach(){
        return Masach;
    }
    public double getdongia(){
        return dongia;
    }
    public String getnxb(){
        return nxb;
    }
    public int soluong(){
        return soluong;
    }
    public void nhap(Scanner sc){
        System.out.print("Ma sach: ");
        Masach = sc.next();
        System.out.print("Ngay,thang,nam nhap: ");
        ngaynhap = sc.nextInt();
        thangnhap = sc.nextInt();
        namnhap = sc.nextInt();
        System.out.print("Don gia: ");
        dongia = sc.nextDouble();
        System.out.print("So luong: ");
        soluong =sc.nextInt();
        System.out.print("Nha xuat ban: ");
        nxb = sc.next();
    }
    public void xuat() {
        System.out.println("------------------------------");
        System.out.println("Masach:  " + Masach);
        System.out.println("Ngay nhap: " + ngaynhap + "/" + thangnhap + "/" + namnhap);
        System.out.println("Don gia: " + dongia);
        System.out.println("So luong: " + soluong);
        System.out.println("Nhaxuatban: " + nxb);
    }
}

class Sachgiaokhoa extends Sach {
    private String tinhtrang;
    public Sachgiaokhoa() {
    }
    public Sachgiaokhoa(String Masach, int ngaynhap, int thangnhap, int namnhap,double dongia, int soluong , String nxb , String tinhtrang)
    {
        super(Masach,ngaynhap,thangnhap,namnhap,dongia,soluong,nxb);
        this.tinhtrang = tinhtrang;
    }
    public double tinhthanhtien(){
        if (tinhtrang.equalsIgnoreCase("moi")){
            return soluong *dongia ;
        }
        return soluong * dongia *0.5;
    }
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Tinh trang (moi hoac cu): ");
        tinhtrang = sc.next();
    }
    public void xuat() {
        super.xuat();
        System.out.println("Tinh trang: " +tinhtrang);
        System.out.println("Thanh tien: " +tinhthanhtien());
        System.out.println("------------------------------");
    }
}
class Sachthamkhao extends Sach {
    private double thue;
    public Sachthamkhao() {
    }

    public Sachthamkhao(String Masach, int ngaynhap, int thangnhap, int namnhap,double dongia, int soluong , String nxb ,double thue)
    {
        super(Masach,ngaynhap,thangnhap,namnhap,dongia,soluong,nxb);
        this.thue = thue;
    }
    public double tinhthanhtien(){
        return soluong *dongia + thue;
    }
    public void nhap(Scanner sc){
        super.nhap(sc);
        System.out.print("Nhap thue: ");
        thue= sc.nextDouble(); 
    }
    public void xuat(){
        super.xuat();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " +tinhthanhtien()); 
        System.out.println("------------------------------");
    }
}

class Quanly {
    public static void main(String[] args){
        int sosgk, sostk, i;
        double tongtiengk,tongtientk,tbdongia;
        boolean timthay;
        Sachgiaokhoa sachgiaokhoa;
        Sachthamkhao sachthamkhao;
        Scanner sc = new Scanner(System.in);
        ArrayList<Sachgiaokhoa> listsgk = new ArrayList<>();
        ArrayList<Sachthamkhao> liststk = new ArrayList<>();
        System.out.print("Nhap so sach giao khoa: ");
        sosgk = sc.nextInt();
        for (i = 0; i < sosgk; i++) {
            sachgiaokhoa = new Sachgiaokhoa();
            sachgiaokhoa.nhap(sc);
            listsgk.add(sachgiaokhoa);
        }
        System.out.print("Nhap so sach tham khao: ");
        sostk = sc.nextInt();
        for (i = 0; i < sostk; i++) {
            sachthamkhao = new Sachthamkhao();
            sachthamkhao.nhap(sc);
            liststk.add(sachthamkhao);
        }
        tongtiengk = 0;
        System.out.println("\nDanh sach SGK");
        for (i = 0; i < sosgk; i++) {
            sachgiaokhoa = listsgk.get(i);
            sachgiaokhoa.xuat();
            tongtiengk = tongtiengk + sachgiaokhoa.tinhthanhtien();
        }
        tongtientk = 0;
        tbdongia = 0;
        System.out.println("\nDanh sach STK");
        for (i = 0; i < sostk; i++) {
            sachthamkhao = liststk.get(i);
            sachthamkhao.xuat();
            tongtientk = tongtientk + sachthamkhao.tinhthanhtien();
            tbdongia = tbdongia + sachthamkhao.getdongia();
        }

        System.out.println("\nKet Qua");
        System.out.println("Tong thanh tien sach giao khoa: " + tongtiengk);
        System.out.println("Tong thanh tien sach tham khao: " + tongtientk);
        if (sostk > 0) {
            tbdongia = tbdongia / sostk;
            System.out.println("Trung binh don gia sach tham khao: " + tbdongia);
        } else {
            System.out.println("Khong co sach tham khao de tinh trung binh don gia.");
        }
        System.out.println("\nSGK cua NXB X");
        timthay = false;
        for (i = 0; i < sosgk; i++) {
            sachgiaokhoa = listsgk.get(i);
            if (sachgiaokhoa.getnxb().equalsIgnoreCase("X")) {
                sachgiaokhoa.xuat();
                timthay = true;
            }
        }
        if (timthay == false) {
            System.out.println("Khong tim thay sach.");
        }
    }
}