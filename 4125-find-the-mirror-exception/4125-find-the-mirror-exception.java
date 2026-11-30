class Solution {
    public int check(int n)
    {
        int z=0;
        while(n>0)
        {
            int p=n%10;
            z=(z*10)+p;
            n=n/10;
        }
        return z;
    }
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i:nums)
        {
            set.add(i);
        }
        HashSet<Integer> temp=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            if(!temp.contains(nums[i]))
            {
                int p=check(nums[i]);
                if(!set.contains(p))
                {
                    return nums[i];
                }
                else
                {
                    temp.add(p);
                }
            }
        }
        return -1;
    }
}