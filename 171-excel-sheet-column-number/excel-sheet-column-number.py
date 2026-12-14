class Solution(object):
    def titleToNumber(self, columnTitle):
        ans = 0
        for ch in columnTitle:
            ans = ans * 26 + ord(ch) - 64
        return ans