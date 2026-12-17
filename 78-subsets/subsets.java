class Solution {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(arr, 0, new ArrayList<>(), res);
        return res;
    }
    void backtrack(int[] arr, int index, ArrayList<Integer> list, List<List<Integer>> res){
        //base
        if(index == arr.length){
            res.add(new ArrayList<>(list));
            return;
        }
        //choose
        list.add(arr[index]);
        //explore
        backtrack(arr, index+1, list, res);
        //unexplore
        list.remove(list.size()-1);
        //unchoose
        backtrack(arr, index+1, list, res);
    }
}