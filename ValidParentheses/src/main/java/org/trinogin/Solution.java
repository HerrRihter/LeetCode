package org.trinogin;
import java.util.Stack;
public class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char n : s.toCharArray()) {
            if (n == '(' || n == '[' || n == '{') {
                stack.push(n);
            }
            else {
                if (stack.isEmpty()) {
                    return false;
                }
                if (n == ')' && stack.peek() == '(' ||
                        n == '}' && stack.peek() == '{' ||
                        n == ']' && stack.peek() == '[') {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}