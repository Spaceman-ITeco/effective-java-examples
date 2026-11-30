package forwork.lesson5.task2;

public class Magazine implements Printable{

    Magazine(String name){
        this.name=name;
    }
    String name;
    @Override
    public void print() {
        System.out.println("Magazine name: " + name);
    }

   public static void printMagazines(Printable[] printable){
       for (Printable p: printable) {
           if (p instanceof Magazine)
               p.print();
       }
   }
}
