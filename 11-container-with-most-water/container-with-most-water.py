class Solution(object):
    def maxArea(self, height):
        l, r, maxi = 0, len(height)-1, 0
        while l<r:
            h = min(height[l], height[r])
            maxi = max(maxi, (r-l)*h)
            while(l<r and height[l]<=h):
                l+=1
            while(l<r and height[r]<=h):
                r-=1
        return maxi