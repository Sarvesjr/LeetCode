class Solution {
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(arr, 0, new ArrayList<>(), result);
        return result;
    }
    void backtrack(int[] arr, int index, ArrayList<Integer> list, List<List<Integer>> result){
        //base case
        if(index == arr.length){
            result.add(new ArrayList<>(list));
            return;
        }
        //choose
        list.add(arr[index]);
        //explore
        backtrack(arr, index+1, list, result);
        //unexplore
        list.remove(list.size()-1);
        //exclude
        backtrack(arr, index+1, list, result);
    }
}