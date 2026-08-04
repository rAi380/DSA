import java.util.*;
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();
        int arr[] = new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            int currTemp = temperatures[i];
            while(!stack.isEmpty() && temperatures[stack.peek()]<currTemp){
                arr[stack.peek()] = i - stack.peek();
                stack.pop();
            }
            stack.push(i);
        }
        return arr;
    }
}