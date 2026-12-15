class Solution {
  public:
    int nodeLevel(vector<vector<int>>& adj, int x) {
        int n = adj.size();

        vector<int> vis(n, 0);
        queue<int> q;

        q.push(0);
        vis[0] = 1;

        int level = 0;

        while (!q.empty()) {
            int sz = q.size();

            for (int i = 0; i < sz; i++) {
                int node = q.front();
                q.pop();

                if (node == x)
                    return level;

                for (int nei : adj[node]) {
                    if (!vis[nei]) {
                        vis[nei] = 1;
                        q.push(nei);
                    }
                }
            }

            level++;
        }

        return -1;
    }
};