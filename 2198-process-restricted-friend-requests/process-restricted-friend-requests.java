class DSU{
    int n;
    int []par;
    int []size;
    DSU(int n){
        this.n = n;
        par = new int[n];
        size = new int[n];
        for(int i=0;i<n;i++){
            par[i] = i;
            size[i] = 1;
        }
    }
    int find(int x){
        if(par[x]==x) return x;
        return par[x] = find(par[x]);
    }
    void union(int x,int y){
        int a = find(x);
        int b = find(y);
        if(a==b) return;
        if(size[a]==size[b]){
            int temp = a;
            a = b;
            b = temp;
        }
        par[b] = a;
        size[a]+=size[b];
    }
}
class Solution {
    public boolean[] friendRequests(int n, int[][] rs, int[][] req) {
        DSU dsu = new DSU(n);
        boolean []ans = new boolean[req.length];
        for(int i=0;i<req.length;i++){
            int u = req[i][0];
            int v = req[i][1];
            int a = dsu.find(u);
            int b= dsu.find(v);
            boolean flag = true;
            for(int []r:rs){
                int x = dsu.find(r[0]);
                int y = dsu.find(r[1]);
                if((a==x && b==y) || (a==y && b==x)){
                    flag = false;
                    break;
                }
            }
            if(flag){
                dsu.union(a,b);
                ans[i] = true;
            }
            else ans[i] = false;
        }
        return ans;
    }
}