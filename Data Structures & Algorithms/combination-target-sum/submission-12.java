class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        sum(nums, res, target, 0, 0, new ArrayList<>());
        return res;
    }

    private void sum(int[] nums, List<List<Integer>> res, int target, int cur, int i, List<Integer> temp){
        if(cur == target){
            res.add(new ArrayList<>(temp));
            return;
        }
        if(i >= nums.length || cur > target) return;

        temp.add(nums[i]);
        sum(nums, res, target, cur + nums[i], i, temp);
        temp.remove(temp.size() - 1);
        sum(nums, res, target, cur, i+1, temp);
    }
}
