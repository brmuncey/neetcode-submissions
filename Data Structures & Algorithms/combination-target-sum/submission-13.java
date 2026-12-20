class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        search(nums, target, res, 0, 0, new ArrayList<>());
        return res;
    }

    private void search(int[] nums, int target, List<List<Integer>> res, int cur, int i, List<Integer> temp){
        if(target == cur){
            res.add(new ArrayList<>(temp));
            return;
        }
        if(i >= nums.length || cur > target) return;

        temp.add(nums[i]);
        search(nums, target, res, cur + nums[i], i, temp);
        temp.remove(temp.size() - 1);
        search(nums, target, res, cur, i+1, temp);
    }
}
