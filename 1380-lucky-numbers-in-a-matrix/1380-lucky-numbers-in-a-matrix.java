class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> result=new ArrayList<>();
        for(int i=0;i<matrix.length;i++){
            int rowmin=matrix[i][0];
            int colmin=0;
            for(int j=0;j<matrix[i].length;j++){
                if(matrix[i][j]<rowmin){
                    rowmin=matrix[i][j];
                    colmin=j;
                }

            }
        
        boolean isMaxinCol=true;
        for(int k=0;k<matrix.length;k++){
            if(matrix[k][colmin]>rowmin){
                isMaxinCol=false;
                break;
            }
        }
        if(isMaxinCol){
            result.add(rowmin);
        }
        }
        return result;
    }
}