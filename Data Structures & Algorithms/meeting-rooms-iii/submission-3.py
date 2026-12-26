class Solution:
    def mostBooked(self, n: int, meetings: List[List[int]]) -> int:
        # min-heap by available time then room number
        free = list(range(n))
        heapq.heapify(free)

        used = [0] * n
        meetings.sort(key=lambda x: x[0])

        reserved = [] # reserved rooms (room, next available time)


        for start, end in meetings:
            duration = end - start
            while reserved and reserved[0][0] <= start:
                _, room = heapq.heappop(reserved)
                heapq.heappush(free, room)
            
        
            if free:
                room = heapq.heappop(free)
                actual_end = end
            else:
                available_time, room = heapq.heappop(reserved)
                actual_end = available_time + duration

            used[room] += 1
            heapq.heappush(reserved, (actual_end, room))
            
        
        print(used)
        return used.index(max(used))
            
        

        