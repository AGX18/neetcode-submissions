class Solution:
    def splitArray(self, nums: List[int], k: int) -> int:
        l = max(nums) # min_sum_possible
        r = sum(nums) # max_sum_possible

        while l < r:
            m = (l + r) // 2
            if self.isValid(nums, m, k):
                r = m
            else:
                l = m + 1
        
        return r
    
    def isValid(self, nums, n_sum, k):

        count = 1
        curr = 0
        for e in nums:
            curr += e
            if curr > n_sum:
                count += 1
                curr = e 
        
        return count <= k