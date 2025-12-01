import java.util.Date;

public class DatPhong {
    // KHẢ NĂNG TRUY CẬP MẶC ĐỊNH
    String soDatPhong;
    Phong phong;
    Nguoi khach;
    Date ngayBatDau;
    int soNgay;

    public DatPhong(Phong phong, Nguoi khach, Date ngayBatDau, int soNgay) {
        this.soDatPhong = "DP" + System.currentTimeMillis();
        this.phong = phong;
        this.khach = khach;
        this.ngayBatDau = ngayBatDau;
        this.soNgay = soNgay;
    }

    public double tinhTongGia() {
        // Truy cập phương thức public của Phong
        return phong.tinhGiaPhong() * soNgay;
    }

    @Override
    public String toString() {
        // Trả về số đặt phòng (được dùng trong check-in/out)
        return soDatPhong;
    }
}