import java.time.Year;

public abstract class MayTinh implements IAction {
    private String maMay;
    private String hangSX;
    private double giaGoc;
    private int namSX;

    public MayTinh() {
    }

    public MayTinh(String maMay, String hangSX, double giaGoc, int namSX) {
        setMaMay(maMay);
        setHangSX(hangSX);
        setGiaGoc(giaGoc);
        setNamSX(namSX);
    }

    public String getMaMay() {
        return maMay;
    }

    public void setMaMay(String maMay) {
        if (maMay == null || maMay.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã máy không được để trống!");
        }
        this.maMay = maMay.trim();
    }

    public String getHangSX() {
        return hangSX;
    }

    public void setHangSX(String hangSX) {
        if (hangSX == null || hangSX.trim().isEmpty()) {
            throw new IllegalArgumentException("Hãng sản xuất không được để trống!");
        }
        this.hangSX = hangSX.trim();
    }

    public double getGiaGoc() {
        return giaGoc;
    }

    public void setGiaGoc(double giaGoc) {
        if (Double.isNaN(giaGoc) || Double.isInfinite(giaGoc) || giaGoc < 0) {
            throw new IllegalArgumentException("Giá gốc không hợp lệ (không được âm hoặc NaN/vô cực)!");
        }
        this.giaGoc = giaGoc;
    }

    public int getNamSX() {
        return namSX;
    }

    public void setNamSX(int namSX) {
        int namHienTai = Year.now().getValue();
        if (namSX < 1970 || namSX > namHienTai) {
            throw new IllegalArgumentException("Năm sản xuất phải nằm trong khoảng 1970 - " + namHienTai + "!");
        }
        this.namSX = namSX;
    }

    // Phương thức trừu tượng từ IAction: mỗi loại máy có cách tính giá bán khác nhau
    @Override
    public abstract double tinhGiaBan();

    @Override
    public void hienThiThongTin() {
        if (maMay == null || hangSX == null || namSX < 1970) {
            throw new IllegalStateException("Thông tin máy tính chưa được khởi tạo đầy đủ!");
        }
        System.out.printf("Mã: %s | Hãng: %s | Năm SX: %d | Giá gốc: %,.0f VNĐ", maMay, hangSX, namSX, giaGoc);
    }
}
