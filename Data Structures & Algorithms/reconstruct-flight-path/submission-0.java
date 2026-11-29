class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        // this question is normal dfs but normal dfs wont work here -> since a ticks can have no more destinltions which is that is the dead end so
        // we r goign to use PQ + post order dfs -> full explaantion on notes
        
        // forming the adj list
        // airport -> list of destinations
        Map<String , PriorityQueue<String>> adjList = new HashMap<>();

        for(List<String> t : tickets){
            String from = t.get(0);
            String to = t.get(1);

            adjList.putIfAbsent(from , new PriorityQueue<>());
            adjList.get(from).add(to); // since this is a directed graph
        }

        // now our main part starts
        List<String> route = new ArrayList<>();
        // our post order dfs -> starting from jfk
        dfs("JFK" , adjList , route);

        // since this is a post order dfs , order will be in reversed so , we reverse it to give us a correct form
        Collections.reverse(route);
        return route;
    }

    // our main part
    public void dfs(String currAirport , Map<String , PriorityQueue<String>> adjList , List<String> route){
        // first get the neighbours
        PriorityQueue<String> neighbours = adjList.get(currAirport);

        // we iterate thrufh its destinations in alphabetical order
        while(neighbours != null && !neighbours.isEmpty()){
            String nextAirport = neighbours.poll();
            dfs(nextAirport , adjList , route);
        }

        // after visiting all its neighbiurs only we add the current airport
        route.add(currAirport);
    }
}