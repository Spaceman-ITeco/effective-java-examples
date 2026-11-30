package forwork.lesson5.task2;

public class PrintableMain {
    public static void main(String[] args){
    Printable[] printables = {
      new Book("Adventures of Lorry"), new Book("History of Britain"), new Magazine("Max")
    };
        for (Printable printable: printables)
        {printable.print();}

        System.out.println("Статический вывод журналов");
        Magazine.printMagazines(printables);
        System.out.println("Статический вывод книг");
        Book.printBooks(printables);
    }
}
