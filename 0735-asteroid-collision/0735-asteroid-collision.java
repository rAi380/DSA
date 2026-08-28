import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] a) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < a.length; i++) {
            int curr = a[i];
            boolean destroyed = false;
            while (!stack.isEmpty() && stack.peek() > 0 && curr < 0) {
                int peek = stack.peek();
                if (peek < -curr) {
                    stack.pop();
                } 
                else if (peek == -curr) {
                    stack.pop();
                    destroyed = true;
                    break;
                } 
                else {
                    destroyed = true;
                    break;
                }
            }
            if (!destroyed) {
                stack.push(curr);
            }
        }
        int[] arr = new int[stack.size()];
        for (int i = 0; i < stack.size(); i++) {
            arr[i] = stack.get(i);
        }
        return arr;
    }
}