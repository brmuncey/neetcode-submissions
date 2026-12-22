class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        search(candidates, target, res, 0, 0, new ArrayList<>());
        return res;
    }

    private void search(int[] nums, int target, List<List<Integer>> res, int i, int cur, List<Integer> temp){
        if(cur == target){
            res.add(new ArrayList<>(temp));
            return;
        }

        if(i >= nums.length || target < cur) return;

        temp.add(nums[i]);
        search(nums, target, res, i+1, cur + nums[i], temp);
        temp.remove(temp.size()-1);
        while(i + 1 < nums.length && nums[i] == nums[i + 1]) i++;
        search(nums, target, res, i + 1, cur, temp);
    }
}
