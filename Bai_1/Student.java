package Bai_1;

public class Student {
    private int id;
    private String name;
    private int age;

    public Student() {
    }

    public Student(int id, int age, String name) {
        this.id = id;
        this.age = age;
        this.name = name;
    }
    public void PrintInfo(){
        System.out.printf("ID: <%s>, Name: <%s>, Age: <%s>",id,age,name);

    }

    public static void main(String[] args) {
        Student stu = new Student(1, 12, "Lam");
        stu.PrintInfo();
    }
}
