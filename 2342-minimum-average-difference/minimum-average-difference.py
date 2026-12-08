class Solution(object):
    def minimumAverageDifference(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        n, total = len(nums), sum(nums)
        left, best, ans = 0, float('inf'), 0
        for i, x in enumerate(nums):
            left += x
            diff = abs(left // (i + 1) - (total - left) // max(n - i - 1, 1))  # nothing on the right: 0 // 1 = 0
            if diff < best:
                best, ans = diff, i
        return ans