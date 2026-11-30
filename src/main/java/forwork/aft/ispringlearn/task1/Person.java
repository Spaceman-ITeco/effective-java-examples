package forwork.aft.ispringlearn.task1;

public class Person {
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    private String name;
    private int age;
    Person (String name, int age)
    {
        this.age = age;
        this.name = name ;
    }

    public static void main(String[] args){
        Student student = new Student("Igor",19,"MSU");
        System.out.println(student);
        Person person = new Person("Oleg",23);
        System.out.println("Person: name: " + person.getName() + " age: " + person.getAge());
    }

}
