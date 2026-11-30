package forwork.lesson8.task2;

import java.util.Date;

public class Student {


    String firstName;
    String lastName;
    Date birthDate;
    int grade;
    String birthPlace;
    String university;

    public Student()
    {super();}

    public Student(String firstName, String lastName, Date birthDate, int grade, String birthPlace, String university) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.grade = grade;
        this.birthPlace = birthPlace;
        this.university = university;
    }

    public Student(String firstName, String lastName) {
        this.firstName=firstName;
        this.lastName=lastName;
    }

    public Student(String university) {
       this.university=university;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }
}
