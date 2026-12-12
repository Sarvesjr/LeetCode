class Solution(object):
    def pivotIndex(self, nums):
        s, total = 0, 0
        for x in nums:
            total+=x
        for i in range(len(nums)):
            if (s == total-s-nums[i]):
                return i
            s+=nums[i]
        return -1