class Solution {
    public void setZeroes(int[][] m) {
        int row[]=new int[m.length];
        int col[]=new int[m[0].length];
        for(int r=0;r<m.length;r++){
            for(int c=0;c<m[0].length;c++){
                if(m[r][c]==0){
                    row[r]=1;
                    col[c]=1;

                }

            }
        }
        for(int r=0;r<m.length;r++){
            for(int c=0;c<m[0].length;c++){
                if(row[r]==1||col[c]==1){
                    m[r][c]=0;
                }

            }
        }

    }
}