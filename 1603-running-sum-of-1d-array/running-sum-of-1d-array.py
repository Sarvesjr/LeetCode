class Solution(object):
    def runningSum(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        prefixSum = [0]*len(nums)
        prefixSum[0] = nums[0]
        for i in range(1,len(nums)):
            prefixSum[i] = prefixSum[i-1] + nums[i]
        return prefixSum