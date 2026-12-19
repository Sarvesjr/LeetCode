class Solution {
    public boolean validPath(int n, int[][] edges, int source, int dest) {
        int[] parent=new int[n];
        for(int i=0; i<n; i++) parent[i]=i;
        for(int[] e:edges){
            int r1=find(parent, e[0]);
            int r2=find(parent, e[1]);
            if(r1!=r2) parent[r1]=r2;
        }
        return find(parent, source)==find(parent, dest);
    }
    int find(int[] parent, int x){
        if(parent[x]!=x) parent[x]=find(parent, parent[x]);
        return parent[x];
    }
}