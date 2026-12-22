"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def minMeetingRooms(self, intervals: List[Interval]) -> int:
        end_time_max = 0
        for t in intervals:
            end_time_max = max(end_time_max, t.end)

        arr = [0] * (end_time_max + 1)
        for t in intervals:
            arr[t.start] += 1
            arr[t.end] -= 1
        ans = 0
        curr = 0
        for i in range(end_time_max + 1):
            curr += arr[i]
            ans = max(curr, ans)

        return ans 

