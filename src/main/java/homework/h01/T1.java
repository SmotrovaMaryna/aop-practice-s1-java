package homework.h01;

// https://leetcode.com/problems/smallest-even-multiple/
class Solution {
    public int smallestEvenMultiple(int n) {
        if (n % 2 == 0) {
            return n;
        }
        return n * 2;
    }
} 
