package controllers;

import entity.model.Student;
import service.StudentService;
import service.StudentServiceImpl;


public class StudentController {

    private StudentService studentService = new StudentServiceImpl();


    public Student createStudent(Student student){
       return studentService.createStudent(student);
    }

    public Student addSubjectScore(int id, String subject, int score){
        return  studentService.addSubjectAndScore(id, subject, score);
    }

    public int getTotalScoreForStudent(int id){
        return studentService.getTotalScore(id);
    }


}
