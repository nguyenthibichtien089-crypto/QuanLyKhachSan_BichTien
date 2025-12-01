import java.util.ArrayList;
import java.util.List;

public class KhachSan {
    // KHẢ NĂNG TRUY CẬP MẶC ĐỊNH
    String ten;
    String viTri;
    List<Phong> danhSachPhong = new ArrayList<>();

    public KhachSan(String ten, String viTri) {
        this.ten = ten;
        this.viTri = viTri;
    }

    public void themPhong(Phong phong) {
        danhSachPhong.add(phong);
        // Truy cập thuộc tính trực tiếp
        System.out.println("Da them phong " + phong.soPhong + " (" + phong.loaiPhong + ") vao khach san " + ten);
    }
    
    // Giữ phương thức này để Test có thể lấy danh sách phòng
    public List<Phong> layDanhSachPhong() {
        return danhSachPhong;
    }
}