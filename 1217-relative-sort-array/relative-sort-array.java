class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int count[] = new int[1001];
        for(int i =0;i<arr1.length;i++) count[arr1[i]]++;

        int res[] = new int [arr1.length];
        int id =0;
        for(int i =0;i<arr2.length;i++)
        {
            int val = arr2[i];
            while(count[val] > 0)
            {
                res[id] = val;
                id++;
                count[val]--;
            }
        }

        for(int i =0;i<1001;i++)
        {
            int val = count[i];
            if(count[i] > 0)
            {
                while(count[i] >0)
                {
                    res[id] = i;
                    id++;
                    count[i]--;
                }
            }
        }return res;
    }
}