class Solution(object):
    def maxProduct(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        a = 0
        b = 0
        for x in nums:
            x = abs(x)
            if x >= a:
                a, b = x, a
            elif x > b:
                b = x
        return a * b * 100000