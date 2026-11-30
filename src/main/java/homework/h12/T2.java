package homework.h12;
// https://leetcode.com/problems/relative-sort-array/
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] ans = new int[arr1.length];
        int k = 0;

        for (int b : arr2) {
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] == b) {
                    ans[k++] = arr1[i];
                    arr1[i] = -1;
                }
            }
        }

        java.util.Arrays.sort(arr1);
        for (int a : arr1) {
            if (a != -1) {
                ans[k++] = a;
            }
        }

        return ans;
    }
}
