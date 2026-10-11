class Solution {
    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(n%i==0){
                arr.add(i);
            }
        }
        int sum = 0;
        for(int i=0;i<arr.size();i++){
            sum = sum + (int)Math.pow(nums[arr.get(i) - 1],2);
        }
        return sum;
    }
}