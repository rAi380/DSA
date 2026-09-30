class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        Stack<Character> stack = new Stack<>();
        int count = 0;
        int arr[] = new int[seq.length()];
        int k = 0;
        for(int i=0;i<seq.length();i++){
            char ch = seq.charAt(i);
            if(ch=='('){
                stack.push(ch);
                arr[k++] = count % 2;
                count++;
            }
            else if(ch==')'){
                stack.pop();
                count--;
                arr[k++] = count % 2;
                
            }
        }
        return arr;
    }
}