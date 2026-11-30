package forwork;

public class JavaWebinar {
    public static void main(String[] args) {
        double salary=65535.50;
        double yearSalary = salary * 12;
        System.out.println("Hello everybody");
        System.out.println("Programmer month salary " + salary);
        System.out.println("Programmer year salary " + yearSalary);
        var x = 7.7;
        var month = 17;
        double total=0;
        System.out.println(x*3);
        for (int i =0; i<month;i++)
        {   total +=x;
            var x1= x*i;
            System.out.println(x1 +" " + i);
            System.out.println("total " +(i + 1) + " " + total);

        }
    }
}
