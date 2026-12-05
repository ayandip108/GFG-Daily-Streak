class Solution {
    int[] t,vis,l;
    int c,res;
    Stack<Integer> stk;
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        stk = new Stack<>();
        t = new int[n];
        vis = new int[n];
        l = new int[n];
        c = 1;res = 0;
        for(int i=0;i<n;i++){
            if(vis[i]==0) helper(i,adj);
        }
        return res;
    }
    public void helper(int n,ArrayList<ArrayList<Integer>> adj){
        vis[n] = 1;
        t[n]=l[n]=c;
        c++;
        stk.push(n);
        for(int i:adj.get(n)){
            if(vis[i]==0){
                helper(i,adj);
                l[n] = Math.min(l[n],l[i]);
            }else if(vis[i]==1) l[n] = Math.min(l[n],t[i]);
        }
        // System.out.println(n+" "+l[n]+" "+t[n]);
        if(l[n]==t[n]){
            res++;
            while(true){
                int x = stk.pop();
                vis[x] = 2;
                if(x==n) break;
            }
        }
    }
}

