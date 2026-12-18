class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }
    void backtrack(int[] candidates, int start, int target, ArrayList<Integer> list, List<List<Integer>> res){
        //base
        if(target==0){
            res.add(new ArrayList<>(list));
            return;
        }
        if(target<0) return;

        for(int i=start; i<candidates.length; i++){
            list.add(candidates[i]);
            backtrack(candidates, i, target-candidates[i], list, res);
            list.remove(list.size()-1);
        }
    }
}