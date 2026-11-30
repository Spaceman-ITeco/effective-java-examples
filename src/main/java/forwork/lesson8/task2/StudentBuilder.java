package forwork.lesson8.task2;

import java.util.Date;

public interface StudentBuilder {
    public StudentBuilder firstName(String firstName);
    public StudentBuilder lastName(String lastName);
    public StudentBuilder birthDate(Date birthDate);
    public StudentBuilder grade(int grade);
    public StudentBuilder birthPlace(String birthPlace);
    public StudentBuilder university(String university);

    public Student build();
}
