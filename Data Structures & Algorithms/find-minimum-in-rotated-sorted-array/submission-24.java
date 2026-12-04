class Solution {
    public int findMin(int[] nums) {
        int i=0, j=nums.length - 1;
        //int min = Integer.MAX_VALUE;
        while(i < j){
            int m = i + (j - i)/2;
            //min = Math.min(min, nums[m]);
            if(nums[m] <= nums[j]) j = m;
            else i = m + 1;
        }
        return nums[i];
    }
}