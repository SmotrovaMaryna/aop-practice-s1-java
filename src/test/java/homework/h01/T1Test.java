package homework.h01;

public class T1Test {
    public static void main(String[] args) {
        Solution solution = new Solution();
        if (solution.smallestEvenMultiple(5) != 10) {
            throw new AssertionError("Expected 10");
        }
        if (solution.smallestEvenMultiple(6) != 6) {
            throw new AssertionError("Expected 6");
        }
    }
}