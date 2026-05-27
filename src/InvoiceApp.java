import java.util.Scanner;

public class InvoiceApp {
    static InvoiceManager mgr = new InvoiceManager();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("*************** MENU QUẢN LÝ HÓA ĐƠN ***************");
            System.out.println("1. Thêm hóa đơn");
            System.out.println("2. Sửa hóa đơn");
            System.out.println("3. Xóa hóa đơn");
            System.out.println("4. Hiển thị danh sách hóa đơn");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn:\n");
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1 -> {
                    String code = readNonEmpty("Nhập mã hóa đơn:\n");
                    double amount = readPositiveDouble("Nhập số tiền:\n");
                    mgr.add(new Invoice(nextId++, code, amount));
                    System.out.println("Hóa đơn đã được thêm thành công.");
                }
                case 2 -> {
                    mgr.display();
                    System.out.print("Nhập id hóa đơn cần sửa:\n");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    int idx = mgr.findById(id);
                    if (idx == -1) { System.out.println("Không tìm thấy hóa đơn nào có id = " + id); break; }
                    String code = readNonEmpty("Nhập mã hóa đơn mới:\n");
                    double amount = readPositiveDouble("Nhập số tiền mới:\n");
                    mgr.update(idx, new Invoice(id, code, amount));
                    System.out.println("Hóa đơn đã được sửa thành công.");
                }
                case 3 -> {
                    mgr.display();
                    System.out.print("Nhập id hóa đơn cần xóa:\n");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    int idx = mgr.findById(id);
                    if (idx == -1) { System.out.println("Không tìm thấy hóa đơn nào có id = " + id); break; }
                    mgr.delete(idx);
                    System.out.println("Hóa đơn đã được xoa thành công.");
                }
                case 4 -> mgr.display();
                case 5 -> { return; }
            }
        }
    }

    static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Vui lòng ko để trống !");
        }
    }

    static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v >= 0) return v;
                System.out.println(" Vui lòng nhập số thực >= 0 !");
            } catch (Exception e) {
                System.out.println(" Vui lòng nhập số thực >= 0 !");
            }
        }
    }
}