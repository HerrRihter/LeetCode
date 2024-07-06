class Solution {
    private int getNumberCount(int number) {
        int numCount = 0;
        while (number > 0) {
            numCount++;
            number /= 10;
        }
        return numCount;
    }

    private int[] getDigits(int number) {
        int numCount = getNumberCount(number);
        int[] ans = new int[numCount];
        for (int i = 0; i < numCount; i++) {
            ans[i] = number % 10;
            number = number / 10;
        }
        return ans;
    }

    public boolean isPalindrome(int x) {
        if (x < 0) return false;
        int[] ans = getDigits(x);
        for (int i = 0; i < ans.length / 2; i++) {
            if (ans[i] != ans[ans.length - 1 - i])
                return false;
        }
        return true;
    }
}