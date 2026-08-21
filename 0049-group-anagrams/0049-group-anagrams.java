import java.util.*;
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String word = strs[i];
            if(hm.containsKey(sort(word))==false){
                hm.put(sort(word),new ArrayList<String>());
            } 
            hm.get(sort(word)).add(strs[i]);
        }
        return new ArrayList<>(hm.values());
    }
    public static String sort(String x){
        char v[] = x.toCharArray();
        Arrays.sort(v);
        String g = new String(v);
        return g;
    }
}