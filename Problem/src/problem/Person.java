package problem;

import java.util.ArrayList;

public class Person {
    private String name;
    private ArrayList<Problem> problems
            = new ArrayList<>();

    public Person(String name) {
        this.name = name;
    }

    public void addProblem(Problem problem) {
       problems.add(problem);
    }

    public int getNumberOfProblems() {
        return problems.size();
    }

    public ArrayList<Problem> getProblems() {
        return problems;
    }

    public ArrayList<Problem> getUnsolvedProblems() {
        ArrayList<Problem> unsolvedProblems = new ArrayList<>();

        for (Problem problem : problems) {
            if (!problem.isSolved()) {
                unsolvedProblems.add(problem);
            }
        }

        return unsolvedProblems;
    }
}
