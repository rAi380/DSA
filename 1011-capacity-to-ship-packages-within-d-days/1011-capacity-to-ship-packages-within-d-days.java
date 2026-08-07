class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = Integer.MIN_VALUE;
        int high = 0;
        
        for(int i=0;i<weights.length;i++){
            low = Math.max(low,weights[i]);
            high+=weights[i];
        }
        while(low<high){
            int mid = low + (high - low) / 2;
            int d = check(mid,weights);
            if(d<=days){
                high = mid;
            }else{
                low = mid + 1;
            }
        }
        return low;
    }
    public static int check(int capacity, int weights[]){
        int days = 1;
        int current = 0;
        for(int weight: weights){
            if(current + weight > capacity){
                days++;
                current = weight;
            }else{
                current+=weight;
            }
        }
        return days;
    }
}