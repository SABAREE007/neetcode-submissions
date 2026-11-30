class DisjointSet{
    int[] parent , size;
    // this is the new thing in here 
    int components;

    public DisjointSet(int n) {
        parent = new int[n];
        size = new int[n];
        components = n;  // first time components will be n nodes becuase we have joined those nodes

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int findUPar(int node) {
        if (parent[node] == node) {
            return node;
        }

        return parent[node] = findUPar(parent[node]);
    }

    public boolean unionBySize(int u, int v) {
        // this fuction acts as both ffinding union size(defaultly) and also finds wheather 2 nodes can be unioned or not , and also helps us to find how many components are there(main thing)
        int pu = findUPar(u);
        int pv = findUPar(v);

        if (pu == pv) {
            return false;
        }

        if (size[pu] < size[pv]) {
            parent[pu] = pv;
            size[pv] += size[pu];
        } else {
            parent[pv] = pu;
            size[pu] += size[pv];
        }

        components--;
        return true;
    }
}

class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        // this is a very veyr important question
        // for this we use dse + krusk algorithm but in a little simple twist
        // explanation in notes
        // dsu code in here has little changes so please c it

        int m = edges.length;

        // we need to built a new adjcent 2d list which includes -> u , v , weight , originalIndex
        int[][] newEdges = new int[m][4];

        for(int i =0; i < m; i++){
            // we store them
            newEdges[i][0] = edges[i][0]; // -> u 
            newEdges[i][1] = edges[i][1]; // -> v 
            newEdges[i][2] = edges[i][2]; // -> weight 
            newEdges[i][3] = i; // -> orignal index 
        }

        // since we r applying kruskals algorithm -> we need to sort the edges(based on weights)
        Arrays.sort(newEdges , (a,b) -> Integer.compare(a[2] , b[2]));

        // first we need to find the base mst weight( using kruskals algorithm)
        int baseMstWeight = getMstWeight(n , newEdges , -1 , -1);
        // here we include 2 new parameters(veyr imp) which is -> BanEdge , PickEdge(force incliding)

        // we need 2 list to get all critical and pseudo critical edges
        List<Integer> criticalEdges = new ArrayList<>();
        List<Integer> PseudoCriticalEdges = new ArrayList<>();

        // this is the most imporant part of our code answer
        // we pick every edge in the graph and check and verify it 
        for(int i =0; i < newEdges.length; i++){
            int originalIndex = newEdges[i][3];  // this is why we stores original idex so we get the edge to test
            
            // imporamt parts
            // case 1: to find wheather its critical -> we ban this edge 
            int withoutEdge_MstWeight = getMstWeight(n , newEdges , i , -1); // i tells to ban this i edge
            // case 1:
            if(withoutEdge_MstWeight > baseMstWeight){
                // if mst weight increase when we ban this edge, then this edge becomes critical to the all the Original MSt
                criticalEdges.add(originalIndex);
            }

            //case 2:
            else{
                // we force pick this edge
                int withEdge_MSTWeight = getMstWeight(n , newEdges , -1 , i);
                // case 2: it says when force picking this edge and its resulting mst weight when if it is = to our BaseMSt then , this edge is Psudocritical
                if(withEdge_MSTWeight == baseMstWeight){
                    PseudoCriticalEdges.add(originalIndex);
                }
                // if neighter edge is critcal or pseudo criticla then that edge is useless edge
            }
        }
        return Arrays.asList(criticalEdges, PseudoCriticalEdges); 
    }

    // this is another impornt part -> kruskals algortihm -> to find mst and tell
    // Helper Kruskal's function: skips 'banEdge' and/or force-includes 'pickEdge' first
    public int getMstWeight(int n , int[][] newEdges , int banEdge , int pickEdge){
        DisjointSet ds = new DisjointSet(n);
        int totalWeight =0;

        // if we have to force pick our edge then
        if(pickEdge != -1){
            // then we unite the 2 nodes and add its wight
            int u = newEdges[pickEdge][0];
            int v = newEdges[pickEdge][1];
            int weight = newEdges[pickEdge][2];

            ds.unionBySize(u , v);
            totalWeight += weight;
        }

        //  now we r going to run our main kruskals algorithm
        for(int i =0;i < newEdges.length; i++){
            // if this edge is a ban edge -> then we skip it
            if(i == banEdge){
                continue;
            }

            // if this edge is aldready been done before-> force pickinh it , then we skip this also
            if( i == pickEdge){
                continue;
            }

            int u = newEdges[i][0];
            int v = newEdges[i][1];
            int weight = newEdges[i][2];

            // if both the nodes belong in different componets -> then only we union them and add its weight
            if(ds.unionBySize(u , v)){
                totalWeight += weight;
            }
        }
        // now comes the important part -> we need ot check wheather we made an mst or not
        // for that , our component must be equal to 1(1 whole component = graph = mst)
        if(ds.components != 1){
            return Integer.MAX_VALUE; // if there are multiple componets , we return this so that this would sate the edge is critical
        }
        // if not
        return totalWeight;
    }
}