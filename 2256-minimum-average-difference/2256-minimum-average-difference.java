class Solution {
    public int minimumAverageDifference(int[] nums) { 
        long[] temp=new long[nums.length];
        temp[0]=(long)nums[0];
        for(int i=1;i<nums.length;i++)
        {
            temp[i]=(long)nums[i]+temp[i-1];
        }
        long mine=Long.MAX_VALUE;
        int ind=-1;
        for(int i=0;i<nums.length;i++)
        {
           long z1=temp[i];
           long z2=temp[nums.length-1]-temp[i];
           if(z1!=0)
           {
                z1=temp[i]/(i+1);
           }
           
           if(z2!=0)
           {
            z2=z2/(nums.length-1-i);
           }
           
           long p=Math.abs(z1-z2);
           if(p<mine)
           {
            mine=p;
            ind=i;
           }

        }
        return ind;
    }
}