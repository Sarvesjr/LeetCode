class Solution {
    public boolean isSameTree(TreeNode l, TreeNode r) {
        if(l==null && r==null) return true;
        if(l==null || r==null) return false;
        if(l.val != r.val) return false;
        return isSameTree(l.left,r.left) && isSameTree(l.right, r.right);
    }
}