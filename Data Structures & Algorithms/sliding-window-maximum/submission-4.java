class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> temp = new ArrayList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b - a);
        int l=0;
        for(int r=0; r<nums.length; r++){
            pq.offer(nums[r]);
            if(r >= k - 1){
                temp.add(pq.peek());
                pq.remove(nums[l++]);
            }
        }

        int[] res = new int[temp.size()];
        for(int i=0; i<temp.size(); i++) res[i] = temp.get(i);
        return res;
    }
}
