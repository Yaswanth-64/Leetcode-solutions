class Solution {
    public int[][] flipAndInvertImage(int[][] im) {
        
        int n = im.length;
        int m = im[0].length;

        for(int i =0;i<n;i++)
        {
            int left =0;
            int right= m-1;
            while(left<right)
            {
                int tem = im[i][left];
                im[i][left] = im[i][right];
                im[i][right] = tem;
                left++;
                right--;
            }
        }
        for(int i =0;i<n;i++)
        {
            for(int j =0;j<n;j++)
            {
                if(im[i][j] == 1) im[i][j] = 0;
                else im[i][j] = 1;
            }
        }return im;

    }
}