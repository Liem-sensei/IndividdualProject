package IndividualProject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        QuanLy ql = new QuanLy();
        Scanner sc = new Scanner(System.in);
        ql.addStaff("An", "0901", "Barista");
        ql.addCustomer("Lan", "0911");
        ql.addMenuItem("Ca phe sua", 30000, "Do uong");
        ql.addMenuItem("Tra chanh", 20000, "Do uong");

        while (true) {
            System.out.println("\n=== QUAN LY QUAN CAFE THU CUNG ===");
            System.out.println("1. Xem nhan vien");
            System.out.println("2. Xem khach hang");
            System.out.println("3. Xem menu");
            System.out.println("4. Tao hoa don");
            System.out.println("5. Xem hoa don");
            System.out.println("0. Thoat");
            System.out.print(">> ");

            int c = Integer.parseInt(sc.nextLine());
            switch (c) {
                case 1:
                    ql.getStaff().forEach(System.out::println);
                    break;
                case 2:
                    ql.getCustomers().forEach(System.out::println);
                    break;
                case 3:
                    ql.getMenu().forEach(System.out::println);
                    break;
                case 4:
                    System.out.print("Nhap ID khach (0 = vang lai): ");
                    int cid = Integer.parseInt(sc.nextLine());
                    HoaDon hd = ql.createBill(cid);
                    while (true) {
                        System.out.print("Nhap ID mon (0 = xong): ");
                        int mid = Integer.parseInt(sc.nextLine());
                        if (mid == 0) {
                            break;
                        }
                        MenuItem mi = ql.findMenuItemById(mid);
                        if (mi != null) {
                            hd.addItem(mi);
                        }
                    }
                    System.out.println(hd);
                    break;
                case 5:
                    ql.getBills().forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    return;
            }
        }
    }
}
