class Solution {
    public int totalNumbers(int[] digits) {
        int n = digits.length;
        int val = 0;
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    val = digits[i]*100 + digits[j]*10 + digits[k];
                    if(i==j || i==k || j==k){
                        continue;
                    }
                    if(val>99 && val<=999 && val%2==0){
                        hs.add(val);
                    }
                }
            }
        }
        return hs.size();
    }
}