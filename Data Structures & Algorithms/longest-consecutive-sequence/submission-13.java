class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int n : nums) set.add(n);
        int max = 0;
        for(int n : nums){
            if(!set.contains(n-1)){
                int count=0, x=n;
                while(set.contains(x)) {
                    count++;
                    x++;
                }
                if(max < count) max = count;
            }
        }
        return max;
    }
}
