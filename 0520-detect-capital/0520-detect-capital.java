class Solution {
    public boolean detectCapitalUse(String word) {
        int upper = 0;
        for(int i=0;i<word.length();i++){
            char ch = word.charAt(i);
            if(Character.isUpperCase(ch)){
                upper++;
            }
        }
        if(upper==word.length()){
            return true;
        }else if(upper==0){
            return true;
        }else if(Character.isUpperCase(word.charAt(0)) && upper==1){
            return true;
        }
        return false;
    }
}