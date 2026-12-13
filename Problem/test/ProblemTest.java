import org.junit.jupiter.api.Test;
import problem.Problem;
import problem.ProblemType;

import static org.junit.jupiter.api.Assertions.*;

public class ProblemTest {

    @Test
    public void testThatNewProblemIsNotSolvedByDefault() {
        Problem problem = new Problem("Williams", "Need Money", ProblemType.FINANCIAL);

        assertFalse(problem.isSolved());
    }

    @Test
    public void testThatProblemCanBeMarkedAsSolved() {
        Problem problem = new Problem("Williams", "Need Money", ProblemType.FINANCIAL);

        problem.solve();
        assertTrue(problem.isSolved());
    }

}
