class Solution {
    public boolean isValidBST(TreeNode root) {
        return bfs(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    private boolean bfs(TreeNode node, long min, long max){
        if(node==null) return true;
        if(node.val<=min || node.val>=max) return false;
        return bfs(node.left, min, node.val) && bfs(node.right, node.val, max);
    }
}