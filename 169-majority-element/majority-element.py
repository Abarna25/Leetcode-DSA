class Solution(object):
    def majorityElement(self, nums):
        cand=None
        c=0
        for x in nums:
            if c==0:
                cand=x
            if x==cand:
                c+=1
            else:
                c-=1
        return cand
        
        