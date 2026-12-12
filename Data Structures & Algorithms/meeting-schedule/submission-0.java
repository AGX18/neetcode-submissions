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
        if (intervals.size() == 0) {
            return true;
        }
        Collections.sort(intervals, 
            (a, b) -> Integer.compare(a.start, b.start));
        
        int prevEnd =  intervals.get(0).start;
        for (Interval interval : intervals) {
            if (prevEnd > interval.start) {
                return false;
            }
            prevEnd = interval.end;
        }
        return true;
    }
}
