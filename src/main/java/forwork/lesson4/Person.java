package forwork.lesson4;

public class Person {
    public static void main(String[] args){
        Person person = new Person();
        Person person1 = new Person("Anton",45);
        person.talk();
        person1.move();
       System.out.println(person1.fullName);
}
     String fullName;
     int age;
     public void talk()
     {System.out.println("Такой-то Person "+ new Person().hashCode() + " говорит" );}
    public void move()
    {System.out.println("Такой-то Person "+ new Person().hashCode() + " двигается" );}
    public Person()
    {}
    public Person(String fullName, int age)
    {this.fullName=fullName;
    this.age=age;}
}
