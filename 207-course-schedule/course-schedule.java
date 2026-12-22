class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            int course=prerequisites[i][0];
            int pre=prerequisites[i][1];
            adj.get(pre).add(course);
        }
        boolean[] visited=new boolean[numCourses];
        boolean[] pathvisited=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            if(!visited[i]){
                if(dfs(i,adj,visited,pathvisited)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean dfs(int node,ArrayList<ArrayList<Integer>> adj,boolean[] visited,boolean[] pathvisited){
        visited[node]=true;
        pathvisited[node]=true;
        for(int neighbour:adj.get(node)){
            if(pathvisited[neighbour]){
                return true;
            }
            if(!visited[neighbour]){
                if(dfs(neighbour,adj,visited,pathvisited)){
                    return true;
                }
            }
        }
        pathvisited[node]=false;
        return false;
    }
}