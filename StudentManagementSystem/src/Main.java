import controllers.StudentController;
import entity.model.Gender;
import entity.model.Grade;
import entity.model.Student;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    StudentController studentController = new StudentController();

    Student studentCreated = studentController.createStudent(new Student("SAMUEL", "OMOSEFUNMI", 15, Gender.MALE, Grade.FOURTH_GRADE));

    Student student = studentController.createStudent(new Student("NEW_STUDENT", "NEW_STUDENT_LASTNAME", 15, Gender.MALE, Grade.FOURTH_GRADE));

    System.out.println(studentCreated);
    System.out.println(student);

    studentCreated =  studentController.addSubjectScore(1, "MATHEMATICS", 20);

    studentController.addSubjectScore(2, "ENGLISH", 20);
    studentController.addSubjectScore(2, "PHYSICS", 50);
    studentController.addSubjectScore(2, "CHEMISTRY", 100);

    System.out.println(studentCreated);
    System.out.println(student);

    System.out.println(studentController.getTotalScoreForStudent(2));


}
