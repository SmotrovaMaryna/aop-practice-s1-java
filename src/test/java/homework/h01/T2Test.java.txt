package homework.h01;

public class T2Test {
    public static void main(String[] args) {
        SolutionT2 solution = new SolutionT2();
        if (solution.countOdds(3, 7) != 3) {
            throw new AssertionError("Expected 3");
        }
        if (solution.countOdds(8, 10) != 1) {
            throw new AssertionError("Expected 1");
        }
    }
}