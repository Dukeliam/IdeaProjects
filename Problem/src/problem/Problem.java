package problem;

import java.util.ArrayList;

public class Problem {
    private String name;

    private String description;
    private ProblemType type;
    private boolean isSolved;

    public Problem(String name, String description, ProblemType type) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.isSolved = false;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ProblemType getType() {
        return type;
    }

    public boolean isSolved() {
        return isSolved;
    }

    public void solve() {
        isSolved = true;
    }

}
