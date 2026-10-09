class Solution {
    public int minInsertions(String s) {
        int count = 0;
        int append = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='('){
                if(count%2==1){
                    append++;
                    count--;
                }
                count+=2;
            }else if(ch==')'){
                count--;
                if(count<0){
                    append++;
                    count = 1;
                }
                
            }
        }
        return append + count;
    }
}