package Bai_5;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student ds[] = new Student[100];
        int n = 0;

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. In danh sách");
            System.out.println("3. Tìm sinh viên GPA cao nhất");
            System.out.println("4. Tổng số sinh viên");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Nhập số lượng: ");
                n = sc.nextInt();

                for (int i = 0; i < n; i++) {
                    ds[i] = new Student();
                    System.out.println("Nhập sinh viên thứ " + (i + 1));
                    ds[i].input();
                }
            }

            else if (choice == 2) {
                for (int i = 0; i < n; i++) {
                    ds[i].print();
                }
            }

            else if (choice == 3) {
                if (n == 0) {
                    System.out.println("Danh sách rỗng!");
                } else {
                    Student max = ds[0];

                    for (int i = 1; i < n; i++) {
                        if (ds[i].getGpa() > max.getGpa()) {
                            max = ds[i];
                        }
                    }

                    System.out.println("Sinh viên có GPA cao nhất:");
                    max.print();
                }
            }

            else if (choice == 4) {
                System.out.println("Tổng sinh viên: " + Student.getTotalStudent());
            }

        } while (choice != 0);
    }
}
