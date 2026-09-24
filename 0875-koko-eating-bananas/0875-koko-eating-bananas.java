class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = Integer.MIN_VALUE;
        for(int i=0;i<piles.length;i++){
            max = Math.max(max,piles[i]);
        }
        int ans = max;
        int low = 1;
        int high = max;
        while(low < high){
            int mid = (low + high)/2;
            int sum = 0;
            for(int i=0;i<piles.length;i++){
                sum+=(piles[i] + mid - 1)/mid;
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