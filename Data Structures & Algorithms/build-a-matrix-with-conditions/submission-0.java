class Solution {
    public int[][] buildMatrix(int k, int[][] rowConditions, int[][] colConditions) {
        // full explanation on notes
        // for this we r going to use toposort
        // we use toposort in here to get order of placements for number in thier respctov row and col indexes

        List<Integer> rowOrder = topoSort(k , rowConditions);
        List<Integer> colOrder = topoSort(k , colConditions);

        // step 2: cycle check ( 1 above 2 , and 2 above 1) like that
        if(rowOrder.size() < k || colOrder.size() < k){
            return new int[0][0];
        }

        // from here very very imporant steps
        // we need to get the row and col coordinates(indexes) to place the numbers so
        // step 3:
        int[] rowPos = new int[k+1];
        int[] colPos = new int[k+1];

        for(int i =0; i < k; i++){
            int numberInThisRow = rowOrder.get(i);
            rowPos[numberInThisRow] = i; // Save: "numberInThisRow goes in row i"

            int numberInThisCol = colOrder.get(i);
            colPos[numberInThisCol] = i; // Save: "numberInThisCol goes in col i"
        }

        // now step 4: buildin thr matrix k x k
        int[][] matrix = new int[k][k];
        // since numbers are from 1 to k so
        for(int num = 1; num <=k; num++){
            // first we get the num's position for row and col indexes
            int r = rowPos[num];
            int c = colPos[num];

            matrix[r][c] = num;
        }

        return matrix;
    }

    // our veyr very imporant helper
    public List<Integer> topoSort( int k , int[][] conditions){
        List<Integer> order = new ArrayList<>();

        // now building adj list
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0; i <= k;i++){
            adjList.add(new ArrayList<>());
        }
        
        // sinc ethis is a toposort -> we need an indegree array
        int[] inDegree = new int[k+1];
        for(int[] c : conditions){
            int u = c[0]; int v = c[1];
            adjList.get(u).add(v);
            inDegree[v]++;
        }

        // mian steps
        Queue<Integer> q = new LinkedList<>();
        for(int i =1; i <= k; i++){
            if(inDegree[i] == 0){
                q.offer(i);
            }
        }

        // our main loop
        while(!q.isEmpty()){
            int curr = q.poll();
            order.add(curr);

            for(int neighbour : adjList.get(curr)){
                inDegree[neighbour]--;
                if(inDegree[neighbour] == 0){
                    q.offer(neighbour);
                }
            }
        }

        return order;
    }
}