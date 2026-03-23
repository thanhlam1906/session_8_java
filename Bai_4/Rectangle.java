package Bai_4;

import java.util.ArrayList;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    public double getArea(){
        return width* height;
    }
    public double getPerimeter(){
        return (width + height)*2;
    }
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return "{" +
                "width=" + width +
                ", height=" + height + ", area=" + getArea() + ", perimeter= " + getPerimeter() +
                '}';
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5,  2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        System.out.println("Rectangle 1: "+r1.toString());
        System.out.println("Rectangle 2: "+r2.toString());
        System.out.println("Rectangle 3: "+r3.toString());

        ArrayList<Rectangle> list = new ArrayList<>();
        list.add(r1);
        list.add(r2);
        list.add(r3);
        Rectangle max = list.get(0);
        for (Rectangle r : list){
            if(r.getArea() > max.getArea()){
                max = r;
            }
        }
        System.out.println("Hình chữ nhật có diện tích lớn nhất");
        System.out.println(max);
    }
}
