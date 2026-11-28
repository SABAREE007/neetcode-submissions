class Solution {

    // this class contains -> neighbour node , weights(values)
    static class Pair{
        String node;
        double weight;

        Pair(String node , double weight){
            this.node = node;
            this.weight = weight;
        } 
    }
    

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {

        // we have 2 methods for this 
        // 1st method regular dfs which we have done -> works with shorter contraint
        // 2nd method if contraints are larger then we have o go with disjoint sets
        // give in notes section


        // first we need to pair equations -> values;
        // since this is a graph -> we need an ajceny list
        // this follows an undirected graph with weights -> here weights represnts the value in u -> v where u / v = value which is the weight of the edge
        Map<String , List<Pair>> adjList = new HashMap<>();
        // initilization and making of adj list
        for(int i =0; i < equations.size(); i++){
            String u = equations.get(i).get(0);
            String v = equations.get(i).get(1);
            // its respective value in values array
            double val = values[i];

            // initialization
            adjList.putIfAbsent(u , new ArrayList<>());
            adjList.putIfAbsent(v , new ArrayList<>());

            //now making the list
            // since this follows the undirected graphs and it follows a speial rule for inverse when a / b = val then -> b / a = 1.0 / val; so
            adjList.get(u).add(new Pair( v , val));  // forward ->  u / v = val
            adjList.get(v).add(new Pair( u , 1.0 / val));  // backward -> v / u = 1.0 / val
        }

        // now its time to process the queries
        double[] result = new double[queries.size()];
        for(int i =0; i < queries.size(); i++){
            String start = queries.get(i).get(0);
            String end = queries.get(i).get(1);

            // for this our goal is to find its respective value so
            // if either start is not there or end variables is not there in the equations then
            if(!adjList.containsKey(start) || !adjList.containsKey(start)){
                result[i] = -1.0;
            }
            else if(start.equals(end)){
                // if start and end are equal -> u / u = 1 so
                result[i] = 1.0;
            }
            else{
                // in here we have to process it so 
                // we are going to do simple dfs and we need visisted array so we r going to use set since node is of string
                Set<String> visited = new HashSet<>();
                // our imporant dfs
                result[i] = dfs(start , end , 1.0 , adjList , visited);
                // here 1.0 represtents the current product
                // wait the question is we should divide then why we r muplitplying -> for this -> We multiply the weights along the path because fractions cancel out when chained together:
            }
        }
        return result;
    }

    // veyr evyr imporant part
    public double dfs(String curr , String target , double currentProduct , Map<String , List<Pair>> adj , Set<String> visited){
        
        // veyr important edge case:
        if(curr.equals(target)){
            return currentProduct;
        }
        // fiest we mark the current node as visited
        visited.add(curr);

        // now we visit evry its enighbours
        for(Pair neighbour : adj.get(curr)){
            String v = neighbour.node;
            if(!visited.contains(v)){
                // if and only not visited then we continue exploring with dfs
                // we chain the current product with current wegith and mulitply it and pass to dfs
                double result = dfs( v, target , currentProduct * neighbour.weight , adj , visited);

                // main thing
                if(result != -1.0){
                    return result;
                }
            }
        }
        // if this dfs cant find then
        return -1.0;
    }
}