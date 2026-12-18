class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        search(nums, target, res, 0, 0, new ArrayList<>());
        return res;
    }

    private void search(int[] nums, int target, List<List<Integer>> res, int i, int cur, List<Integer> list){
        if(cur == target){
            res.add(new ArrayList<>(list));
            return;
        }

        if(i >= nums.length || cur > target) return;

        list.add(nums[i]);
        search(nums, target, res, i, cur + nums[i], list);
        list.remove(list.size() - 1);
        search(nums, target, res, i + 1, cur, list);
    }
}
