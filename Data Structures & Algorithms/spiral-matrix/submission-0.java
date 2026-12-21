class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top = 0, bottom = matrix.length ; // heigth
        int left = 0, right = matrix[0].length; // width
        
        List<Integer> result = new ArrayList();
        while(left < right && top < bottom)
        {
            //adding top row to result set
            for(int i = left; i < right; i++)
                result.add(matrix[top][i]);
            top++;
            //System.out.println("top== "+top);

            for(int i = top ; i < bottom; i++)
                result.add(matrix[i][right - 1]);
            right--;
            //System.out.println("right== "+right);

            if(!(left < right && top < bottom))
                break;

            for(int i = right-1 ; i >= left; i--)
            result.add(matrix[bottom - 1][i]);
            bottom--;
            //System.out.println("bottom== "+bottom);

            for(int i = bottom - 1; i >= top; i--)
                result.add(matrix[i][left]);
            left ++;
            //System.out.println("left== "+left);   
        }
        return result;
    }
}
