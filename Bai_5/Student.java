package Bai_5;

import java.util.Scanner;

public class Student {
    private int id;
    private String name;
    private double gpa;

    private static int countStudent = 0;
    final double SCORE_FACTOR = 0.25;
    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public Student() {
        countStudent++;
    }

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập id sinh viên: ");
        this.id = sc.nextInt();
        System.out.print("Nhập tên sinh viên: ");
        this.name = sc.nextLine();
        System.out.print("Nhập gpa sinh viên: ");
        this.gpa = sc.nextDouble();
    }
    public void print(){
        System.out.println("Id sinh viên: " + this.id);
        System.out.println("Tên sinh viên: " + this.name);
        System.out.println("GPA sinh viên: " + this.gpa);
    }
    public double getGpa(){
        return gpa;
    }
    public static int getTotalStudent(){
        return countStudent;
    }

}
