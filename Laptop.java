public class Laptop extends MayTinh {
    private double trongLuong; // kg
    private int dungLuongPin;  // Wh

    public Laptop(String maMay, String hangSX, double giaGoc, int namSX, double trongLuong, int dungLuongPin) {
        super(maMay, hangSX, giaGoc, namSX);
        setTrongLuong(trongLuong);
        setDungLuongPin(dungLuongPin);
    }

    public double getTrongLuong() {
        return trongLuong;
    }

    public void setTrongLuong(double trongLuong) {
        if (Double.isNaN(trongLuong) || Double.isInfinite(trongLuong) || trongLuong <= 0) {
            throw new IllegalArgumentException("Trọng lượng laptop phải là số hợp lệ lớn hơn 0 kg!");
        }
        this.trongLuong = trongLuong;
    }

    public int getDungLuongPin() {
        return dungLuongPin;
    }

    public void setDungLuongPin(int dungLuongPin) {
        if (dungLuongPin <= 0) {
            throw new IllegalArgumentException("Dung lượng pin phải lớn hơn 0 Wh!");
        }
        this.dungLuongPin = dungLuongPin;
    }

    // Giá bán = Giá gốc * 1.1 (thuế VAT 10%), cộng thêm 500.000 nếu siêu nhẹ (< 1.5kg)
    @Override
    public double tinhGiaBan() {
        if (Double.isNaN(getGiaGoc()) || Double.isInfinite(getGiaGoc()) || getGiaGoc() < 0
                || Double.isNaN(trongLuong) || Double.isInfinite(trongLuong) || trongLuong <= 0) {
            throw new IllegalStateException("Dữ liệu không hợp lệ để tính giá bán Laptop!");
        }
        double phuPhiSieuNhe = (trongLuong < 1.5) ? 500_000 : 0;
        return getGiaGoc() * 1.1 + phuPhiSieuNhe;
    }

    @Override
    public void hienThiThongTin() {
        if (getMaMay() == null || getHangSX() == null || getNamSX() < 1970 || dungLuongPin <= 0) {
            throw new IllegalStateException("Thông tin Laptop chưa được khởi tạo đầy đủ!");
        }
        double giaBan = tinhGiaBan();
        System.out.print("[Laptop] ");
        super.hienThiThongTin();
        System.out.printf(" | Trọng lượng: %.2f kg | Pin: %d Wh | Giá bán: %,.0f VNĐ%n",
                trongLuong, dungLuongPin, giaBan);
    }
}
