package org.trinogin;

class Solution {
    public int myAtoi(String s) {
        s = s.trim();
        int sign = 1;
        int index = 0;
        if (s.isEmpty()) {
            return 0;
        }
        if (s.charAt(index) == '-') {
            sign = -1;
            index++;
        } else if (s.charAt(index) == '+') {
            index++;
        }
        long result = 0;
        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            result = result * 10 + (s.charAt(index) - '0');
            if (result > Integer.MAX_VALUE) {
                return sign == -1 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            index++;
        }
        return (int) result * sign;
    }
}