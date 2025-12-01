import java.util.Date;

public class ThongBao {
    // KHẢ NĂNG TRUY CẬP MẶC ĐỊNH
    String maThongBao;
    Date taoVao;
    String noiDung;
    Nguoi nguoiNhan;

    public ThongBao(String noiDung, Nguoi nguoiNhan) {
        this.maThongBao = "TB" + System.currentTimeMillis();
        this.taoVao = new Date();
        this.noiDung = noiDung;
        this.nguoiNhan = nguoiNhan;
    }

    public void gui() {
        // Truy cập thuộc tính ten của Nguoi trực tiếp
        System.out.println("[Thong Bao] Gui den " + nguoiNhan.ten + " (" + nguoiNhan.xemVaiTro() + "): " + noiDung);
    }
}