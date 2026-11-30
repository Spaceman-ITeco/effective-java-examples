package forwork.lesson8.task2;

import java.util.Date;

public class StudentUniversity implements StudentBuilder  {
    String university;

    public StudentUniversity(String university) {
        this.university=university;
    }

    @Override
    public StudentBuilder firstName(String firstName) {
        return null;
    }

    @Override
    public StudentBuilder lastName(String lastName) {
        return null;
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
        this.university = university;
        return this;
    }

    @Override
    public Student build() {
        return new Student(this.university);
    }
}
