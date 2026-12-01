class DisjointSet{
    int[] parent , size;
    int components;

    public DisjointSet(int n){
        parent = new int[n];
        size = new int[n];
        components = n;

        for(int i =0; i < n;i++){
            parent[i] = i;
            size[i] = 1;
        } 
    }

    public int findUPar(int node) {
        if (node == parent[node]) return node;
        return parent[node] = findUPar(parent[node]);
    }

    public void unionBySize(int u, int v) {
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);
        if (ulp_u == ulp_v) return;

        if (size[ulp_u] < size[ulp_v]) {
            parent[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        } else {
            parent[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        }
        components--; // Track remaining connected components live!
    }
}

class Solution {
    public boolean canTraverseAllPairs(int[] nums) {
        // this code is done using DSU algorithm ,
        // dsu code above , with neccessary slight changes

        int n = nums.length;
        // edge case :
        if(n == 1){
            return true; // only 1 element means in here , we have oly 1 node which is conneted to itself so 
        }

        Map<Integer , Integer> primeFactor_to_Index = new HashMap<>();
        DisjointSet ds = new DisjointSet(n);

        // our main part starts here
        // 0 based indexing , our nodes are from 0 to n-1
        for(int i =0; i < n; i++){
            int num = nums[i];
            // veyr imporatn edge case:
            if(num == 1){
                return false;  // 1 is not a prime so
            }

            // veyr veyr imporant main part
            for(int factor =2; factor * factor <= num; factor++){
                // if this a prime factor of the number then
                if(num % factor == 0){
                    // Connect index 'i' with the earlier index that had this prime factor
                    if(primeFactor_to_Index.containsKey(factor)){
                        ds.unionBySize(i , primeFactor_to_Index.get(factor));
                    }
                    else{
                        // if first time seing then
                        primeFactor_to_Index.put(factor , i);
                    }

                    // veyr veyr impornt part
                    // Divide out all powers of 'factor'
                    while(num % factor == 0){
                        num = num / factor;
                    }
                }
            }

            // another veyr evry imporant part
            // If leftover 'num' > 1, it is itself a prime factor!
            if(num > 1){
                if(primeFactor_to_Index.containsKey(num)){
                    ds.unionBySize(i , primeFactor_to_Index.get(num));
                }
                else{
                   // if first time seing then
                    primeFactor_to_Index.put(num , i); 
                }
            }
        }

        // thsi is the final imporna tstep
        // return true if components size is 1( meaning , 1 large graph)
        // if false , then its not a single whole graph 
        return ds.components == 1;

    }
}