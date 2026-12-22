
class Solution {

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // Build graph
        for (int i = 0; i < prerequisites.length; i++) {
            int course = prerequisites[i][0];
            int pre = prerequisites[i][1];

            adj.get(pre).add(course);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] pathVisited = new boolean[numCourses];

        Stack<Integer> st = new Stack<>();

        // Visit every node
        for (int i = 0; i < numCourses; i++) {

            if (!visited[i]) {

                if (dfs(i, adj, visited, pathVisited, st)) {
                    return new int[0];
                }
            }
        }

        // Store stack elements in answer
        int[] ans = new int[numCourses];

        int index = 0;

        while (!st.isEmpty()) {
            ans[index] = st.pop();
            index++;
        }

        return ans;
    }

    public boolean dfs(int node,
                       ArrayList<ArrayList<Integer>> adj,
                       boolean[] visited,
                       boolean[] pathVisited,
                       Stack<Integer> st) {

        visited[node] = true;
        pathVisited[node] = true;

        for (int neighbor : adj.get(node)) {

            // Cycle found
            if (pathVisited[neighbor]) {
                return true;
            }

            if (!visited[neighbor]) {

                if (dfs(neighbor, adj, visited, pathVisited, st)) {
                    return true;
                }
            }
        }

        // Backtracking
        pathVisited[node] = false;

        // Push after visiting all neighbours
        st.push(node);

        return false;
    }
}
