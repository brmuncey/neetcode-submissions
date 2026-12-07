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
    public int minMeetingRooms(List<Interval> intervals) {
        Collections.sort(intervals, (a,b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Interval> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.end, b.end));
        int min=0;
        for(Interval cur : intervals){
            while(!pq.isEmpty() && pq.peek().end <= cur.start) pq.poll();
            pq.offer(cur);
            min = Math.max(min, pq.size());
        }
        return min;
    }
}
