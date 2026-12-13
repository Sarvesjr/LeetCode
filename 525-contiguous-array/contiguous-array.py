class Solution(object):
    def findMaxLength(self, nums):
        for i in range(len(nums)):
            if nums[i]==0:
                nums[i] = -1

        freq = {0:-1}
        s, l = 0, 0

        for i in range(len(nums)):
            s+=nums[i]
            if s in freq:
                l = max(l, i-freq[s])
            else:
                freq[s]=i
        return l