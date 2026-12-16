class Solution {
    public static void permutations(int[] arr, boolean [] visited, ArrayList<Integer> list, List<List<Integer>> res){
        if(list.size()==arr.length){
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i=0; i<arr.length; i++){
            if(!visited[i]){
                visited[i]=true;
                
                list.add(arr[i]);

                permutations(arr, visited, list, res);

                list.remove(list.size()-1);

                visited[i]=false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        permutations(nums, visited, new ArrayList<>(), res);
        return res;
    }
}