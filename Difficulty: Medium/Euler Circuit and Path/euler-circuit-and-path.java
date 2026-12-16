class Solution {

    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        boolean[] visited = new boolean[V];

        int start = -1;
        int oddCount = 0;

        // Find a vertex with at least one edge
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0) {
                start = i;
            }

            if (adj.get(i).size() % 2 != 0) {
                oddCount++;
            }
        }

        // No edges: Euler Circuit
        if (start == -1) {
            return 2;
        }

        // Check connectivity using DFS
        dfs(start, adj, visited);

        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0 && !visited[i]) {
                return 0;
            }
        }

        // Determine Euler Path or Circuit
        if (oddCount == 0) {
            return 2;
        }

        if (oddCount == 2) {
            return 1;
        }

        return 0;
    }

    private void dfs(int node,
                     ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}