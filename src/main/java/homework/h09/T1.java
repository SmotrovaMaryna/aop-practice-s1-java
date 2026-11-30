package homework.h09;

// https://leetcode.com/problems/number-of-good-pairs/
class Solution {
    public int numIdenticalPairs(int[] nums) {
        int count = 0;
        int[] freq = new int[101];
        for (int num : nums) {
            count += freq[num];
            freq[num]++;
        }
        return count;
    }
}
