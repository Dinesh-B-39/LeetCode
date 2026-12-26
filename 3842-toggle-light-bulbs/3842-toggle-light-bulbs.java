class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<bulbs.size();i++)
        {
            int z=bulbs.get(i);
            if(set.contains(z))
            {
                set.remove(z);
                res.remove(Integer.valueOf(z));
            }
            else
            {
                set.add(z);
                res.add(z);

            }
        }
        Collections.sort(res);
        return res;
    }
}