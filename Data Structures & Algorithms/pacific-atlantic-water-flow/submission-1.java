class Solution {

    boolean pacific[][] = null;
    boolean atlantic[][] = null;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
       
        List<List<Integer>> elements = new ArrayList<>();
        int rows = heights.length;
        int cols = heights[0].length;
        pacific = new boolean[rows][cols];
        atlantic = new boolean[rows][cols];
        //first row
        for(int j=0; j < cols;j++)
        {
            DFS(heights, 0 , j,heights[0][j], true, false);
        }
        //last column
        for(int i= 0 ; i< rows;i++)
        {
            DFS(heights, i, cols-1,heights[i][cols-1], false, true);
        }
        //last row
        for(int j= cols-1; j >= 0;j--)
        {
            DFS(heights, rows-1 , j,heights[rows-1][j], false, true);
        }
        //first column
        for(int i=rows - 1; i>=1;i--)
        {
            DFS(heights, i , 0,heights[i][0], true, false);
        }
        for(int i =0 ;i< rows; i++)
        {
            for(int j=0;j< cols; j++)
            {
                if(pacific[i][j] && atlantic[i][j])
                    elements.add(Arrays.asList(i,j));
            }
        }
        return elements;
        
    }
    public void DFS(int[][] h, int i, int j,int prev, boolean p, boolean a)
    {
        int m = h.length;
        int n = h[0].length;
        if(i < 0 || j < 0 || i > m-1 || j > n -1)
        {
            return;
        }
       if(h[i][j] < prev)
        {
            return;
        }
        if(p && pacific[i][j])
        {
            return;
        }
        if(a && atlantic[i][j])
        {
            return;
        }
        if(p) 
            pacific[i][j] = p;
        if(a)
            atlantic[i][j] = a;
        DFS(h, i+1, j,h[i][j], p, a);
        DFS(h, i-1, j,h[i][j], p, a);
        DFS(h, i, j+1,h[i][j], p, a);
        DFS(h, i, j-1,h[i][j], p, a);
        return;
    }
}
