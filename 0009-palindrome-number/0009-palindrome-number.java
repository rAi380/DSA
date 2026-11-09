class Solution {
    public boolean isPalindrome(int x) {
        int rem;
        int y=x;
        int sum=0;
        while(x>0){
            rem=x%10;
            sum=sum*10 + rem;
            x=x/10;
        }
        if(sum==y){
            return true;
        }else{
            return false;
        }
        
        
    }
}