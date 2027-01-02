class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                list.add(ch-'0');
            }
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++)
        {
            if(list.get(i)>max)
            {
                max=list.get(i);
            }
        }
        int sec=Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++)
        {
            if(list.get(i)>sec && list.get(i)!=max)
            {
                sec=list.get(i);
            }
        }
        if(sec==Integer.MIN_VALUE)
        {
            return -1;
        }
        return sec;
    }
}