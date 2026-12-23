class Solution {

    public void dfs(ArrayList<ArrayList<Integer>> graph, boolean[] visited, int node) {

        visited[node] = true;

        for (int nbr : graph.get(node)) {

            if (!visited[nbr]) {
                dfs(graph, visited, nbr);
            }
        }
    }

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean[] visited = new boolean[n];
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {

            int a = edges[i][0];
            int b = edges[i][1];

            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        dfs(graph, visited, source);
        return visited[destination];
    }
}