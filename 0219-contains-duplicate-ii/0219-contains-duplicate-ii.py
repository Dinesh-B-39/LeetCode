class Solution:
    def containsNearbyDuplicate(self, nums: list[int], k: int) -> bool:
        map=dict()
        for i in range(0,len(nums)):
            if nums[i] not in map:
                map[nums[i]]=i
            else:
                p=map[nums[i]]
                if abs(i-p)<=k:
                    return True
                else:
                    map[nums[i]]=i
        return False



        