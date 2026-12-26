class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        ArrayList<String> res = new ArrayList<>();
        HashSet<String> re = new HashSet<>();
        int n = s.length();
        char a[] = s.toCharArray();
        if(n<=10) return res;
        
        re.add(s.substring(0,10));
        for(int i =1;i<=n-10;i++)
        {
            String st = s.substring(i,i+10);
            if(re.contains(st) && !res.contains(st)) res.add(st);
            else re.add(st);
        }

        return res;

    }
}