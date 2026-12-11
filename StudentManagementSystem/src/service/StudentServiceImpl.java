package service;

import entity.model.Gender;
import entity.model.Student;
import entity.repository.StudentRepository;
import entity.repository.StudentRepositoryImpl;

import java.util.List;
import java.util.Map;

public class StudentServiceImpl implements StudentService{

    private static int studentCount = 1;

    private StudentRepository studentRepository = new StudentRepositoryImpl();

    @Override
    public Student createStudent(Student student) {
        validateStudentName(student);
        studentAgeValidator(student);
        studentGenderValidator(student);
        student.setId(studentCount);
        studentCount++;
        if (studentRepository.save(student)) return student;
        return null;
    }

    @Override
    public Student addSubjectAndScore(int id, String subject, int score) {
        Student student = studentRepository.findStudentById(id);
        Map<String, Integer>  subjectAndScore = student.getSubjectAndScores();
        subjectAndScore.put(subject, score);
        if (studentRepository.save(student)) return student;
        return null;
    }

    @Override
    public int getTotalScore(int studentId) {
        int totalScore = 0;
       Student student = studentRepository.findStudentById(studentId);
       Map<String, Integer> subjectAndScore = student.getSubjectAndScores();
       List<Integer> scores = subjectAndScore.values().stream().toList();

       for(int score : scores) totalScore += score;
       return totalScore;


    }



    private static void studentGenderValidator(Student student) {
        if(student.getGender() != Gender.FEMALE && student.getGender() != Gender.MALE) throw new IllegalArgumentException("gender must be male or female");
    }

    private static void studentAgeValidator(Student student) {
        if(student.getAge() < 10) throw new IllegalArgumentException("student age cannot be less than 10");
    }

    private static void validateStudentName(Student student) {
        if(student.getFirstName() == null && student.getLastName() == null) throw new IllegalArgumentException("student name cannot be null");
    }


}
