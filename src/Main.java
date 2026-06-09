import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Asset> assets = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readInt("Chọn chức năng: ");

            switch (choice) {
                case 1:
                    addAsset();
                    break;
                case 2:
                    printReport();
                    break;
                case 3:
                    searchMenu();
                    break;
                case 4:
                    updatePurchasePrice();
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== QUẢN LÝ TÀI SẢN =====");
        System.out.println("1. Nhập tài sản");
        System.out.println("2. Xuất báo cáo");
        System.out.println("3. Tìm kiếm");
        System.out.println("4. Sửa giá mua");
        System.out.println("5. Thoát");
    }

    private static void addAsset() {
        System.out.println("\n1. Nhập Máy tính");
        System.out.println("2. Nhập Thiết bị mạng");
        int type = readInt("Chọn loại tài sản: ");

        if (type != 1 && type != 2) {
            System.out.println("Loại tài sản không hợp lệ.");
            return;
        }

        String assetCode = readString("Nhập mã tài sản: ");
        String name = readString("Nhập tên tài sản: ");
        double purchasePrice = readDouble("Nhập giá mua: ");

        if (type == 1) {
            String ram = readString("Nhập RAM: ");
            String cpu = readString("Nhập CPU: ");
            // Sử dụng super() thông qua constructor của Computer
            assets.add(new Computer(assetCode, name, purchasePrice, ram, cpu));
            System.out.println("Đã thêm máy tính.");
        } else {
            int numberOfPorts = readInt("Nhập số cổng: ");
            // Sử dụng super() thông qua constructor của NetworkDevice
            assets.add(new NetworkDevice(assetCode, name, purchasePrice, numberOfPorts));
            System.out.println("Đã thêm thiết bị mạng.");
        }
    }

    private static void printReport() {
        if (assets.isEmpty()) {
            System.out.println("Danh sách tài sản đang trống.");
            return;
        }

        System.out.println("\n===== BÁO CÁO TÀI SẢN =====");
        for (Asset asset : assets) {
            System.out.println(asset);
            // Tính Đa hình: gọi showValue cho bất kỳ loại Asset nào
            showValue(asset);
        }
    }

    private static void searchMenu() {
        System.out.println("\n1. Tìm theo assetCode (String)");
        System.out.println("2. Tìm theo purchasePrice (double - lớn hơn mức nhập)");
        int choice = readInt("Chọn kiểu tìm kiếm: ");

        if (choice == 1) {
            String code = readString("Nhập mã tài sản cần tìm: ");
            searchAsset(code); // Gọi nạp chồng phương thức với tham số String
        } else if (choice == 2) {
            double price = readDouble("Nhập mức giá mua: ");
            searchAsset(price); // Gọi nạp chồng phương thức với tham số double
        } else {
            System.out.println("Lựa chọn tìm kiếm không hợp lệ.");
        }
    }

    // Overloading: Tìm theo mã tài sản
    private static void searchAsset(String assetCode) {
        boolean found = false;
        for (Asset asset : assets) {
            if (asset.getAssetCode().equalsIgnoreCase(assetCode)) {
                System.out.println("Tìm thấy: " + asset);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy tài sản có mã: " + assetCode);
        }
    }

    // Overloading: Tìm theo giá mua (lớn hơn mức nhập)
    private static void searchAsset(double purchasePrice) {
        boolean found = false;
        for (Asset asset : assets) {
            if (asset.getPurchasePrice() > purchasePrice) {
                System.out.println(asset);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có tài sản nào có giá mua lớn hơn " + purchasePrice);
        }
    }

    private static void updatePurchasePrice() {
        if (assets.isEmpty()) {
            System.out.println("Danh sách tài sản đang trống.");
            return;
        }

        String code = readString("Nhập mã tài sản cần cập nhật giá mua: ");
        for (Asset asset : assets) {
            if (asset.getAssetCode().equalsIgnoreCase(code)) {
                double newPrice = readDouble("Nhập giá mua mới: ");
                asset.setPurchasePrice(newPrice);
                System.out.println("Đã cập nhật giá mua mới cho tài sản: " + asset.getAssetCode());
                return;
            }
        }

        System.out.println("Không tìm thấy tài sản có mã: " + code);
    }

    // Phương thức thể hiện tính đa hình
    public static void showValue(Asset a) {
        System.out.println("Giá trị hiện tại của tài sản: " + a.getMarketValue());
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        while (value.isEmpty()) {
            System.out.print(prompt);
            value = scanner.nextLine().trim();
        }
        return value;
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số thực hợp lệ.");
            }
        }
    }
}
