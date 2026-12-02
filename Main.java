import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<IAction> danhSachMay = new ArrayList<>();

        // 1. Tạo các đối tượng hợp lệ
        try {
            danhSachMay.add(new Laptop("LT01", "Dell", 18_000_000, 2024, 1.25, 65));
            danhSachMay.add(new Desktop("DT01", "HP", 15_000_000, 2023, "Mid Tower", true));
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi khởi tạo dữ liệu: " + e.getMessage());
        }

        // 2. Thử nghiệm xử lý ngoại lệ với dữ liệu không hợp lệ
        try {
            MayTinh mayLoi = new Laptop("", "Asus", 12_000_000, 2024, 1.5, 50);
            danhSachMay.add(mayLoi);
        } catch (IllegalArgumentException e) {
            System.out.println("Bắt ngoại lệ mã máy rỗng: " + e.getMessage());
        }

        try {
            MayTinh mayGiaAm = new Desktop("DT02", "Lenovo", -5_000_000, 2024, "Mini ITX", false);
            danhSachMay.add(mayGiaAm);
        } catch (IllegalArgumentException e) {
            System.out.println("Bắt ngoại lệ giá gốc âm: " + e.getMessage());
        }

        try {
            MayTinh laptopPinLoi = new Laptop("LT02", "Apple", 25_000_000, 2025, 1.2, -10);
            danhSachMay.add(laptopPinLoi);
        } catch (IllegalArgumentException e) {
            System.out.println("Bắt ngoại lệ dung lượng pin: " + e.getMessage());
        }

        // 3. Hiển thị danh sách thông qua giao diện IAction (bắt ngoại lệ nếu đối tượng chưa hợp lệ)
        System.out.println("\n=== Danh sách máy tính hợp lệ ===");
        for (IAction may : danhSachMay) {
            try {
                may.hienThiThongTin();
            } catch (IllegalStateException e) {
                System.err.println("Lỗi hiển thị thông tin: " + e.getMessage());
            }
        }
    }
}
