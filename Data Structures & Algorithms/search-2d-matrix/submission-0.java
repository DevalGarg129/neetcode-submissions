class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int[] result = new int[n*m];

        int idx = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                result[idx++] = matrix[i][j];
            }
        }

        for(int i = 0; i < result.length; i++){
            if(result[i] == target){
                return true;
            }
        }
        return false;
    }
}
