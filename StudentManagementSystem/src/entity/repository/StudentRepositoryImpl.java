package entity.repository;

import entity.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    private List<Student> students = new ArrayList<>();

    @Override
    public boolean save(Student student){
        return students.add(student);
    }

    @Override
    public Student findStudentById(int id){
        for(Student student: students) if(student.getId() == id) return student;
        return null;
    }

    @Override
    public boolean deleteStudent(Student student){
        return students.remove(student);
    }



}
