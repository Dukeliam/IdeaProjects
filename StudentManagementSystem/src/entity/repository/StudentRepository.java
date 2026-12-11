package entity.repository;

import entity.model.Student;

public interface StudentRepository {

    boolean save(Student student);

    Student findStudentById(int id);

    boolean deleteStudent(Student student);
}
