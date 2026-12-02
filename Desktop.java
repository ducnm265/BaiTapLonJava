public class Desktop extends MayTinh {
    private String loaiCase;
    private boolean coManHinhKem;

    public Desktop(String maMay, String hangSX, double giaGoc, int namSX, String loaiCase, boolean coManHinhKem) {
        super(maMay, hangSX, giaGoc, namSX);
        setLoaiCase(loaiCase);
        this.coManHinhKem = coManHinhKem;
    }

    public String getLoaiCase() {
        return loaiCase;
    }

    public void setLoaiCase(String loaiCase) {
        if (loaiCase == null || loaiCase.trim().isEmpty()) {
            throw new IllegalArgumentException("Loại case không được để trống!");
        }
        this.loaiCase = loaiCase.trim();
    }

    public boolean isCoManHinhKem() {
        return coManHinhKem;
    }

    public void setCoManHinhKem(boolean coManHinhKem) {
        this.coManHinhKem = coManHinhKem;
    }

    // Giá bán = Giá gốc * 1.1 + 3.000.000 nếu có màn hình kèm theo
    @Override
    public double tinhGiaBan() {
        if (Double.isNaN(getGiaGoc()) || Double.isInfinite(getGiaGoc()) || getGiaGoc() < 0) {
            throw new IllegalStateException("Giá gốc không hợp lệ để tính giá bán Desktop!");
        }
        double tienManHinh = coManHinhKem ? 3_000_000 : 0;
        return getGiaGoc() * 1.1 + tienManHinh;
    }

    @Override
    public void hienThiThongTin() {
        if (getMaMay() == null || getHangSX() == null || getNamSX() < 1970 || loaiCase == null) {
            throw new IllegalStateException("Thông tin Desktop chưa được khởi tạo đầy đủ!");
        }
        double giaBan = tinhGiaBan();
        System.out.print("[Desktop] ");
        super.hienThiThongTin();
        System.out.printf(" | Case: %s | Kèm màn hình: %s | Giá bán: %,.0f VNĐ%n",
                loaiCase, (coManHinhKem ? "Có" : "Không"), giaBan);
    }
}
