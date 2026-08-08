class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int high = Integer.MIN_VALUE;
        int low = 1;
        for(int i=0;i<piles.length;i++){
            high = Math.max(high,piles[i]);
        }
        int ans = high;
        while(low<high){
            int mid = (low + high)/2;
            int sum = 0;
            int k = 0;
            while(k<piles.length){
                sum += (piles[k] + mid - 1) / mid;
                k++;
            }
            if(sum<=h){
                ans = mid;
                high = mid;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
}