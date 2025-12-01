public class TaiKhoan implements IHanhDongTaiKhoan {
    // KHẢ NĂNG TRUY CẬP MẶC ĐỊNH
    String ma;
    String matKhau;
    String trangThai;

    public TaiKhoan(String ma, String matKhau) {
        this.ma = ma;
        this.matKhau = matKhau;
        this.trangThai = "Kich hoat";
    }

    public boolean xacMinhMatKhau(String matKhauNhap) {
        return matKhau.equals(matKhauNhap);
    }

    @Override
    public boolean datLaiMatKhau(String matKhauMoi) {
        this.matKhau = matKhauMoi;
        return true;
    }
}