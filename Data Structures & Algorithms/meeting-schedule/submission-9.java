/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        if(intervals.isEmpty()) return true;
        Collections.sort(intervals, (a,b) -> Integer.compare(a.start, b.start));
        
        Interval prev = null;
        for(Interval cur : intervals){
            if(prev == null){
                prev = cur;
            } else {
                if(prev.end > cur.start) return false;
                else prev = cur;
            }
        }
        return true;
    }
}
