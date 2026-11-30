package forwork.lesson8.task2;

public class BuildStudent {
    public static void main(String[] args){
    StudentBuilder studentBuilder = new StudentName("Sveta","Petrova");
Student student = studentBuilder.build();
System.out.println(student.getFirstName());
    StudentBuilder studentBuilder1 = new StudentUniversity("MSU");
        Student student1 = studentBuilder1.build();
        System.out.println(student1.getUniversity());
}
}
