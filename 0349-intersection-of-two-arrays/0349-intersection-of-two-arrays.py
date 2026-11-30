class Solution:
    def intersection(self, nums1: list[int], nums2: list[int]) -> list[int]:
        Set=set()
        nums1.sort()
        nums2.sort()
        i=0
        j=0
        while i<len(nums1) and j<len(nums2):
            if nums1[i]<nums2[j]:
                i+=1
            elif nums2[j]<nums1[i]:
                j+=1
            else:
                Set.add(nums1[i])
                i+=1
                j+=1
        return list(Set)
        