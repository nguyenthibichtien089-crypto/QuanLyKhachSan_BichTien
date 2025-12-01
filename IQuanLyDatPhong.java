import java.util.Date;

public interface IQuanLyDatPhong {
    DatPhong taoDatPhong(Phong phong, Date ngayBatDau, int soNgay);
    boolean huyDatPhong(String maDatPhong);
}