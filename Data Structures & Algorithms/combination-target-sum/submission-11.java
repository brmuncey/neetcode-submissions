class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        search(nums, target, res, 0, 0, new ArrayList<>());
        return res;
    }

    private void search(int[] nums, int target, List<List<Integer>> res, int i, int cur, List<Integer> temp){
        if(target == cur){
            res.add(new ArrayList<>(temp));
            return;
        }
        if(i >= nums.length || cur > target) return;

        temp.add(nums[i]);
        search(nums, target, res, i, cur + nums[i], temp);
        temp.remove(temp.size() - 1);
        search(nums, target, res, i+1, cur, temp);
    }
}
