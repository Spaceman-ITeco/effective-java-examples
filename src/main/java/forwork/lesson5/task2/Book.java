package forwork.lesson5.task2;

public class Book implements Printable{

    String name;

    Book(String name)
    {this.name=name;}
    @Override
    public void print() {
 System.out.println("Book name: " + name);
    }

    public static void  printBooks(Printable[] printable)
    {  for (Printable p: printable) {
        if (p instanceof Book)
            p.print();
    }}
}
