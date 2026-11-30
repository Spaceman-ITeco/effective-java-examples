package forwork.lesson8.task2;

import java.util.Date;

public class StudentName implements StudentBuilder {

    String firstName;
    String lastName;

    public StudentName()
    {super();}

    public StudentName(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public StudentBuilder firstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    @Override
    public StudentBuilder lastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    @Override
    public StudentBuilder birthDate(Date birthDate) {
        return null;
    }

    @Override
    public StudentBuilder grade(int grade) {
        return null;
    }

    @Override
    public StudentBuilder birthPlace(String birthPlace) {
        return null;
    }

    @Override
    public StudentBuilder university(String university) {
        return null;
    }

    @Override
    public Student build() {
        return new Student(this.firstName,this.lastName);

    }
}
