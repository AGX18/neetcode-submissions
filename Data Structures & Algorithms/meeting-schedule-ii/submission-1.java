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
        int[] start = new int[intervals.size()];
        int[] end = new int[intervals.size()];
        int i = 0;
        for (Interval interval : intervals) {
            start[i] = interval.start;
            end[i] = interval.end;
            i++;
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int e = 0;
        int s = 0;
        int count = 0;
        int max = 0;
        while (s < start.length) {
            if (start[s] < end[e]) {
                s++;
                count++;
            }
            else {
                e++;
                count--;
            }
            max = Math.max(count, max);
        }

        return max;
    }
}
