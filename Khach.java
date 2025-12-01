import java.util.Date;

public class Khach extends Nguoi implements IQuanLyDatPhong {

    // KHẢ NĂNG TRUY CẬP MẶC ĐỊNH
    int tongPhongDaDat;

    @Override
    public String xemVaiTro() {
        return "Khach";
    }

    @Override
    public DatPhong taoDatPhong(Phong phong, Date ngayBatDau, int soNgay) {
        return new DatPhong(phong, this, ngayBatDau, soNgay);
    }

    @Override
    public boolean huyDatPhong(String maDatPhong) {
        // Truy cập thuộc tính ten của Nguoi
        System.out.println(ten + " da huy dat phong: " + maDatPhong);
        return true;
    }
}