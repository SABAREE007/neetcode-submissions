class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        // explanantion givein in notes
        // this is done by using topological sort
        // base case:
        if(n ==1){
            return Arrays.asList(0);
        }

        // build adj list
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i =0; i < n; i++){
            adjList.add(new ArrayList<>());
        }

        // for topo sort , we need a degree array to store degree
        int[] degree = new int[n];
        for(int[] e : edges){
            int u = e[0]; int v = e[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);

            degree[u]++;
            degree[v]++;
        }

        // add all the nodes into the queue which has degree of 1(leaf nodes)
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i < n;i++){
            if(degree[i] == 1){
                q.offer(i);
            }
        }

        // our main topo sort starts here
        int remainingNodes = n;
        while(remainingNodes > 2){
            int leafCount = q.size();
            remainingNodes -= leafCount;

            for(int i =0; i < leafCount; i++){
                int node = q.poll();
                for(int neighbour : adjList.get(node)){
                    // we need to delete this node so 
                    degree[neighbour]--;
                    // if this node becomes a leaf node then
                    if(degree[neighbour] == 1){
                        q.offer(neighbour);
                    }
                }
            }
        }

        // retunr the list
        return new ArrayList<>(q);
    }
}