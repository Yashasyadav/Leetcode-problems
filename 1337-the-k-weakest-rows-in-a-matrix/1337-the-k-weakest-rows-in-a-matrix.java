class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int m=mat.length;
        int[] weaker =new int[k];
        int [] sol=new int[m];
        
        for (int i = 0; i < m; i++) {
            int soll = 0;
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == 1) {
                    soll++;
                }
            }
            sol[i] = soll;
        }

        for(int i=0;i<k;i++){
            int min=Integer.MAX_VALUE;
            int index=-1;
            for(int j=0;j<m;j++){
                if(sol[j]<min){
                    min=sol[j];
                    index=j;
                }
            }
            weaker[i]=index;
            sol[index]=Integer.MAX_VALUE;
        }
        return weaker;
    }
}