import java.util.Date;

public class Test {
    public static void main(String[] args) {
        System.out.println("--- KHOI TAO HE THONG ---");
        
        // 1. Tao khach san
        KhachSan ks = new KhachSan("Ho Vy", "Da Nang");
        
        // 2. Tao cac doi tuong Phong 
        // P1: DON (500k/ngay) -> 500k * 1.0 = 500,000
        Phong p1 = new Phong("101", "DON", 500000); 
        // P2: VIP (1tr/ngay) -> 1tr * 1.5 = 1,500,000
        Phong p2 = new Phong("201", "VIP", 1000000); 
        
        ks.themPhong(p1);
        ks.themPhong(p2);

        // 3. Tao nguoi dung
        Khach khachA = new Khach();
        khachA.setTen("Mai Van Long"); // Dùng setter duy nhất cho tên để khởi tạo
        khachA.taiKhoan = new TaiKhoan("k001", "123456");

        LeTan leTanB = new LeTan();
        leTanB.setTen("Lam Dai Long");
        leTanB.taiKhoan = new TaiKhoan("l001", "password");
        
        System.out.println("------------------------------------");

        System.out.println("--- KIEM TRA DAT PHONG VA TRANG THAI ---");
        
        // Truy cập thuộc tính trangThai trực tiếp
        System.out.println("T.thai P1 truoc dat: " + p1.trangThai); 
        
        int soNgayDat = 3;
        // Khach A dat phong VIP (P2)
        DatPhong dpA = khachA.taoDatPhong(p2, new Date(), soNgayDat);
        
        double tongGiaA = dpA.tinhTongGia();
        System.out.println("Khach " + khachA.ten + " da dat phong " + p2.soPhong + " (" + p2.loaiPhong + ")");
        System.out.println("Gia 1 ngay (da tinh he so): " + (int)p2.tinhGiaPhong() + " VND");
        System.out.println("Tong gia dat phong trong " + soNgayDat + " ngay: " + (int)tongGiaA + " VND"); 
        
        // Cap nhat ho so 
        khachA.capNhatHoSo("99 Le Duan", "0901234567", "a@example.com");
        System.out.println("Ho so khach " + khachA.ten + " da duoc cap nhat dia chi moi: " + khachA.diaChi);
        
        // Gui thong bao
        ThongBao tbDatPhong = new ThongBao("Dat phong " + dpA.toString() + " thanh cong!", khachA);
        tbDatPhong.gui();
        
        System.out.println("------------------------------------");

        System.out.println("--- KIEM TRA CHECK-IN/OUT ---");
        
        // 1. Le tan check-in -> Trang thai P2 chuyển thành "Đang ở"
        leTanB.checkInKhach(dpA, p2); 
        System.out.println("T.thai P2 sau Check-in: " + p2.trangThai); 

        // 2. Le tan check-out -> Trang thai P2 chuyển thành "Đang dọn dẹp"
        leTanB.checkOutKhach(dpA, p2);
        System.out.println("T.thai P2 sau Check-out: " + p2.trangThai); 
    }
}