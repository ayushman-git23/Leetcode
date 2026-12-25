class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[][]res=new int[m][n];

        for(int i=0;i<indices.length;i++){

            int targetrow=indices[i][0];
            int targetcol=indices[i][1];

            for(int row=0;row<m;row++){
                res[row][targetcol]++;
            }

            for(int col=0;col<n;col++){
                res[targetrow][col]++;
            }
        }

        int oddcount=0;
        for(int i=0;i<res.length;i++){
            for(int j=0;j<res[i].length;j++){
                if(res[i][j]%2!=0){
                    oddcount++;
                }
            }
        }
        return oddcount;
        
        
    }
}