package Bai_6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product ds[] = new Product[100];
        int n = 0;
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm theo khoảng giá");
            System.out.println("4. Tổng số sản phẩm");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Nhập số lượng cần thêm: ");
                int m = sc.nextInt();
                sc.nextLine();

                for (int i = 0; i < m; i++) {
                    ds[n] = new Product(); // ID tự tăng
                    System.out.println("Nhập sản phẩm thứ " + (n + 1));
                    ds[n].input();
                    n++;
                }
            }

            else if (choice == 2) {
                for (int i = 0; i < n; i++) {
                    ds[i].print();
                }
            }

            else if (choice == 3) {
                double min, max;
                System.out.print("Nhập giá min: ");
                min = sc.nextDouble();
                System.out.print("Nhập giá max: ");
                max = sc.nextDouble();

                System.out.println("Sản phẩm trong khoảng giá:");
                for (int i = 0; i < n; i++) {
                    if (ds[i].getPrice() >= min && ds[i].getPrice() <= max) {
                        ds[i].print();
                    }
                }
            }

            else if (choice == 4) {
                System.out.println("Tổng sản phẩm: " + (Product.AUTO_ID - 1));
            }

        } while (choice != 0);
    }
}
