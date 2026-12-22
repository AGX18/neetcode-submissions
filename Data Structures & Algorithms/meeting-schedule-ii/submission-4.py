"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def minMeetingRooms(self, intervals: List[Interval]) -> int:
        if not intervals:
            return 0
        starts = [x.start for x in intervals] 
        starts.sort()
        ends = [x.end for x in intervals] 
        ends.sort()
        
        curr = 0
        ans = 0
        end_index = 0
        for i in range(len(starts)):
            if starts[i]< ends[end_index]:
                curr += 1
            else:
                end_index += 1
        
            ans = max(ans, curr)
        
        return ans



