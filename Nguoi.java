public abstract class Nguoi {
    // KHẢ NĂNG TRUY CẬP MẶC ĐỊNH
    String ten;
    String diaChi;
    String email;
    String dienThoai;
    String loaiTaiKhoan;
    TaiKhoan taiKhoan;

    public void capNhatHoSo(String diaChiMoi, String dienThoaiMoi, String emailMoi) {
        this.diaChi = diaChiMoi;
        this.dienThoai = dienThoaiMoi;
        this.email = emailMoi;
    }

    public abstract String xemVaiTro();
    
    public void setTen(String ten) {
        this.ten = ten;
    }
}