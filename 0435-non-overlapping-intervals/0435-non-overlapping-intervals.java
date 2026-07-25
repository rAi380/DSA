import java.util.*;
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(row, col) -> Integer.compare(row[1],col[1]));
        int count = 1;
        int lastEnd = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>=lastEnd){
                lastEnd = intervals[i][1];
                count++;
            }
        }
        return intervals.length - count;
    }
}