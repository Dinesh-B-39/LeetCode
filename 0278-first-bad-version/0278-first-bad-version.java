/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int st=0;
        int end=n;
        while(st<=end)
        {
            int mid=(int)(((long)st+end)/2);
            if(isBadVersion(mid))
            {
                end=mid-1;
            }
            else
            {
                st=mid+1;
            }
        }
        return st;
        
    }
}