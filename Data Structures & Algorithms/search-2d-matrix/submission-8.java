class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l=0, r=matrix[0].length-1;
        for(int i=0; i<matrix.length; i++){
            if(matrix[i][l] <= target && target <= matrix[i][r]){
                if(binarySearch(matrix[i], target)) return true;
            }
        }
        return false;
    }

    private boolean binarySearch(int[] nums, int target){
        int l=0, r=nums.length-1;
        while(l <= r){
            int m = l + (r-l)/2;
            if(target == nums[m]) return true;
            if(target < nums[m]) r = m - 1;
            else l = m + 1;
        }
        return false;
    }
}
