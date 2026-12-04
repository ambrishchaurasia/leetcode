class Solution(object):
    def firstMatchingIndex(self, s):
        n=len(s)
        for i in range(0,len(s)):
            if s[i]==s[n-i-1]:
                return i
        return -1

        """
        :type s: str
        :rtype: int
        """
        