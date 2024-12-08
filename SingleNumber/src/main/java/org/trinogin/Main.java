package org.trinogin;

public class Main {
    public static void main(String[] args) {
        int[] nums = new int[]{7, 7, 8, 1, 1, 3, 4, 2, 4, 2, 3};
        Solution singleNumber = new Solution();
        System.out.println(singleNumber.singleNumber(nums));
    }
}