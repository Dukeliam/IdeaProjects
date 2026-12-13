import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import problem.Person;
import problem.Problem;
import problem.ProblemType;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonTest {

    @Test
    public void testThatPersonCanAddProblem() {
        Person person = new Person("Williams");
        Problem problem = new Problem("School Fees",
                "I need money for school fees",
                ProblemType.FINANCIAL);

        person.addProblem(problem);
        assertEquals(1, person.getNumberOfProblems());
    }

    @Test
    public void testThatPersonCanGetAllProblems() {
        Person person = new Person("Williams");
        Problem problem1 = new Problem("School Fees",
                "I need money for school fees",
                ProblemType.FINANCIAL);
        Problem problem2 = new Problem("Play Games",
                "I need playstation",
                ProblemType.FINANCIAL);

        person.addProblem(problem1);
        person.addProblem(problem2);
        assertEquals(2, person.getProblems().size());
    }

    @Test
    public void testThatPersonCanGetUnsolvedProblems() {
        Person person = new Person("Williams");
        Problem problem1 = new Problem("School Fees",
                "I need money for school fees",
                ProblemType.FINANCIAL);
        Problem problem2 = new Problem("Play Games",
                "I need playstation",
                ProblemType.FINANCIAL);
        Problem problem3 = new Problem("Far from God",
                "I need to read my bible",
                ProblemType.SPIRITUAL);

        person.addProblem(problem1);
        person.addProblem(problem2);
        person.addProblem(problem3);
        problem1.solve();
        assertEquals(2, person.getUnsolvedProblems().size());
    }

    @Test
    public void testThatPersonGetsEmptyListWhenAllProblemsAreSolved() {
        Person person = new Person("Williams");
        Problem problem1 = new Problem("School Fees",
                "I need money for school fees",
                ProblemType.FINANCIAL);
        Problem problem2 = new Problem("Play Games",
                "I need playstation",
                ProblemType.FINANCIAL);
        Problem problem3 = new Problem("Far from God",
                "I need to read my bible",
                ProblemType.SPIRITUAL);

        person.addProblem(problem1);
        person.addProblem(problem2);
        person.addProblem(problem3);

        problem1.solve();
        problem2.solve();
        problem3.solve();
        assertTrue(person.getUnsolvedProblems().isEmpty());
    }

    @Test
    public void testThatPersonCanGetAllProblemsIncludingSolvedOnes() {
        Person person = new Person("Williams");
        Problem problem1 = new Problem("School Fees",
                "I need money for school fees",
                ProblemType.FINANCIAL);
        Problem problem2 = new Problem("Play Games",
                "I need playstation",
                ProblemType.FINANCIAL);
        Problem problem3 = new Problem("Far from God",
                "I need to read my bible",
                ProblemType.SPIRITUAL);

        person.addProblem(problem1);
        person.addProblem(problem2);
        person.addProblem(problem3);
        problem1.solve();

        assertEquals(3, person.getProblems().size());
    }
}
