class Solution {
    public int trap(int[] height) {
    //    int l = height.length;
    //    int l_max[] = new int[l];
    //     int r_max[] = new int[l];
    //     int max = 0;
    //     //Left max
    //    for(int i=0;i<l;i++){
    //         max=Math.max(max,height[i]);
    //         l_max[i] = max;
    //    }
    //     //Right max
    //     int max1 = 0;
    //     int j=l-1;
    //     for(int i=l-1;i>=0;i--){
    //         max1 = Math.max(max1,height[i]);
    //         r_max[j--] = max1;

    //     }
    //     //Counting blocks
    //     int count = 0;
    //     int block;
    //     for(int i=0;i<l;i++){
    //         block = Math.min(r_max[i],l_max[i]) - height[i];
    //         if(block>0){
    //             count+=block;
    //         }
    //     }
    //     return count;
        int lp = 0;
        int rp = height.length - 1;
        int lmax = 0;
        int rmax = 0;
        int sum = 0;
        while(lp<rp){
            lmax = Math.max(lmax,height[lp]);
            rmax = Math.max(rmax,height[rp]);
            if(lmax<rmax){
                sum+=(lmax - height[lp]);
                lp++;
            }else{
                sum+=(rmax-height[rp]);
                rp--;
            }
        }
        return sum;
    }
}