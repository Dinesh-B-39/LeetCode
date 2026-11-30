class Solution {
    public int countValidStrings(int n, int k) {
        int z=1000000007;
        long p=1;
        for(int i=0;i<k;i++)
        {
            
            p=(p*26)%z;
            // p%=z;
        }
        for(int i=k;i<n;i++)
        {
            
            p=(p*25)%z;
            // p%=z;
        }
        return (int)p;
        
    }
}