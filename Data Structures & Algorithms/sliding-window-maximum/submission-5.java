class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        int i=0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b - a);
        int l=0;
        for(int r=0; r<nums.length; r++){
            pq.offer(nums[r]);
            if(r >= k - 1){
                res[i++] = pq.peek();
                pq.remove(nums[l++]);
            }
        }
        return res;
    }
}
