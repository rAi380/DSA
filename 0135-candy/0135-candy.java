import java.util.*;
class Solution {
    public int candy(int[] ratings) {
        int arr[] = new int[ratings.length];
        Arrays.fill(arr,1);
        int n = ratings.length;
        
        for(int i=1;i<n;i++){
            if(ratings[i]>ratings[i-1]){
                arr[i] = arr[i-1] + 1;
            }
        }
        for(int i=n-2;i>=0;i--){
            if(ratings[i]>ratings[i+1]){
                arr[i] = Math.max(arr[i],arr[i+1] + 1);
            }
        }
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }

        return sum;
    }
}