package Bai_2;

public class Book
{
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public void PrintInfo(){
        System.out.printf("title: <%s>, author: <%s>, price: <%s>",title,author,price);
    }

    public static void main(String[] args) {
        Book b = new Book("toan","Lam", 10000.00);
        b.PrintInfo();
    }
}
