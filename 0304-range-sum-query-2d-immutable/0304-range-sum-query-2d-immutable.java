class NumMatrix {
    int[][] pref;
    public NumMatrix(int[][] matrix) {
        pref = new int[matrix.length][matrix[0].length];
        for(int i =  0 ; i < matrix.length ; i++){
            for(int j =  0 ; j < matrix[0].length ; j++){
                pref[i][j] = matrix[i][j];
            }
        }
    }
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = 0;
        for(int i = row1 ; i <= row2 ; i++){
            for(int j = col1 ; j <= col2 ; j++){
                sum += pref[i][j];
            }
        }
        return sum;
    }
}

