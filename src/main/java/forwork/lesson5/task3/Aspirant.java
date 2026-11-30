package forwork.lesson5.task3;

public class Aspirant extends Student{
    String rabota;
    public Aspirant(String firstName, String lastName, String group, double averageMark,String rabota) {
        super(firstName, lastName, group, averageMark);
        this.rabota=rabota;
    }
    int getScholarship() {
        return averageMark == 5 ? 200 : 180;
    }
}
