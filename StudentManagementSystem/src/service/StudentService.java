package service;

import entity.model.Student;

public interface StudentService {

    Student createStudent(Student student);
    Student addSubjectAndScore(int studentId, String subject, int score);
    int getTotalScore(int studentId);
}
