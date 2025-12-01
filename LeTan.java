import java.util.Date;

public class LeTan extends Nguoi implements IQuanLyDatPhong {

    @Override
    public String xemVaiTro() {
        return "Le Tan";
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

    // Cập nhật trạng thái phòng bằng cách truy cập thuộc tính trực tiếp
    public void checkInKhach(DatPhong datPhong, Phong phong) {
        phong.trangThai = "Dang o"; 
        System.out.println("Le Tan " + ten + " Check-in thanh cong: " + datPhong.toString());
        System.out.println("-> Trang thai phong " + phong.soPhong + " da duoc cap nhat thanh: " + phong.trangThai);
    }

    // Cập nhật trạng thái phòng bằng cách truy cập thuộc tính trực tiếp
    public void checkOutKhach(DatPhong datPhong, Phong phong) {
        phong.trangThai = "Dang don dep"; 
        System.out.println("Le Tan " + ten + " Check-out thanh cong: " + datPhong.toString());
        System.out.println("-> Trang thai phong " + phong.soPhong + " da duoc cap nhat thanh: " + phong.trangThai);
    }
}