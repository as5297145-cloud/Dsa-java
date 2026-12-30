class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int start = matrix[0][0];
        int end = matrix[matrix.length-1][matrix[0].length-1];
        while(start<end){
            int mid = start + (end-start)/2;
            int count = 0;
            int i = matrix.length - 1;
            int j = 0;
            while(i>=0 && j<matrix[0].length){
                if(matrix[i][j]<=mid){
                    count+=i+1;
                    j++;
                }
                else{
                    i--;
                }
            }
            if(count<k){
                start=mid+1;
            }
            else{
                end=mid;
            }
        }
        return start;
    }
}