class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), new boolean[nums.length], res);
        return res;
    }

    void backtrack(int[] nums, ArrayList<Integer> list, boolean[] visited, List<List<Integer>> res){
        //base
        if(list.size()==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i=0; i<nums.length; i++){
            //check if visited
            if(visited[i]) continue; //skipping
            //choose
            list.add(nums[i]);
            visited[i]=true;
            //backtrack
            backtrack(nums, list, visited, res);
            //remove and set to previous
            list.remove(list.size()-1);
            visited[i] = false;
        }
    }
}