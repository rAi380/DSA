import java.util.*;
class Solution {
    public int maxProduct(int n) {
        ArrayList<Integer> arr = new ArrayList<>();
        while(n>0){
            arr.add(n%10);
            n=n/10;
        }
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.size();i++){
            for(int j=i+1;j<arr.size();j++){
                int a = arr.get(j);
                int b = arr.get(i);
                if((a * b )>max){
                    max = a * b;
                }
            }
        }
        return max;
    }
}