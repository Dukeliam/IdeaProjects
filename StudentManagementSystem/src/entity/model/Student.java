package entity.model;


import java.util.HashMap;
import java.util.Map;

public class Student {

    private int id;
    private String firstName;
    private String lastName;
    private int age;
    private Gender gender;
    private Grade grade;
    private Map<String, Integer> subjectAndScores = new HashMap<>();

    public Student(String firstName, String lastName, int age, Gender gender, Grade grade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }


    public Map<String, Integer> getSubjectAndScores() {
        return subjectAndScores;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", grade=" + grade +
                ", subjectAndScores=" + subjectAndScores +
                '}';
    }
}
