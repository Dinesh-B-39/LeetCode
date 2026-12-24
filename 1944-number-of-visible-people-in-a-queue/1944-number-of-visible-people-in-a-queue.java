class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        Stack<Integer> st=new Stack<>();
        st.push(heights[heights.length-1]);
        int[] res=new int[heights.length];
        res[res.length-1]=0;
        int ind=res.length-2;
        for(int i=heights.length-2;i>=0;i--)
        {
            int ele=st.peek();
            if (ele>heights[i])
            {
                res[ind]=1;
                st.push(heights[i]);
                ind-=1;
            }
            else
            {
                int p=0;
                while(!st.isEmpty() && st.peek()<heights[i])
                {
                    p+=1;
                    st.pop();
                }
                if(st.isEmpty())
                {
                    res[ind]=p;
                }
                else
                {
                    res[ind]=p+1;
                }
                
                st.push(heights[i]);
                ind-=1;
            }

        }
        return res;
    }
}