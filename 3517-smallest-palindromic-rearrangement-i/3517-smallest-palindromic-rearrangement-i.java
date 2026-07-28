import java.util.*;
class Solution {
    public String smallestPalindrome(String s) {
        int arr[] = new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        int oddNumber = 0;
        char mid = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                oddNumber++;
                mid = (char)(i+'a');
            }
        }
        if (oddNumber > 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<arr.length;i++){
            int count = arr[i]/2;
            for(int j=1;j<=count;j++){
                sb.append((char)(i+'a'));
            }
        }
        StringBuilder right = new StringBuilder(sb).reverse();
        if(oddNumber==1){
            return sb.toString() + mid + right.toString();
        }else{
            return sb.toString() + right.toString();
        }

    }
}