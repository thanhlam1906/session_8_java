package Bai_6;

import java.util.Scanner;

public class Product {
    int id;
    String name;
    double price;

    // static: tự tăng ID
    static int AUTO_ID = 1;

    // final: mã kho cố định
    final String WAREHOUSE_CODE = "KHO-01";

    // constructor không tham số
    public Product() {
        id = AUTO_ID;
        AUTO_ID++;
    }

    // constructor có tham số
    public Product(String name, double price) {
        id = AUTO_ID;
        AUTO_ID++;

        this.name = name;
        this.price = price;
    }

    // nhập
    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tên sản phẩm: ");
        name = sc.nextLine();

        System.out.print("Nhập giá: ");
        price = sc.nextDouble();
        sc.nextLine();
    }

    // in
    public void print() {
        System.out.println("ID: " + id +
                " | Name: " + name +
                " | Price: " + price +
                " | Kho: " + WAREHOUSE_CODE);
    }

    // getter
    public double getPrice() {
        return price;
    }
}
