public class Phong { 
    // KHẢ NĂNG TRUY CẬP MẶC ĐỊNH (default)
    String soPhong;
    String loaiPhong; // "DON", "DOI", "VIP"
    double giaCoBan;
    String trangThai; // "Trống", "Đang ở", "Đang dọn dẹp"

    public Phong(String soPhong, String loaiPhong, double giaCoBan) {
        this.soPhong = soPhong;
        this.loaiPhong = loaiPhong;
        this.giaCoBan = giaCoBan;
        this.trangThai = "Trong"; 
    }

    public double tinhGiaPhong() {
        double heSoGia = 1.0;
        
        switch (loaiPhong.toUpperCase()) { 
            case "DON":
                heSoGia = 1.0;
                break;
            case "DOI":
                heSoGia = 1.2; 
                break;
            case "VIP":
                heSoGia = 1.5;
                break;
            default:
                heSoGia = 1.0;
        }
        return giaCoBan * heSoGia;
    }
}