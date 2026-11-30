package forwork.aft.ispringlearn.task1;

public class Student extends Person{

    public String getUniversity() {
        return university;
    }

    private String university;
    Student(String name, int age, String university) {
        super(name, age);
        this.university = university;
    }

    @Override
    public String toString() {
        return "Student: " +
                "name: " + getName()+
                 " age: " + getAge()+
                " university: " + getUniversity();
    }
}
