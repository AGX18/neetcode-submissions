class Solution {
    public Map<Integer, Integer> shortestPath(int n, List<List<Integer>> edges, int src) {
        Map<Integer, Integer> shortestDis = new HashMap<>();
        shortestDis.put(src, 0);
        // node -> [neighbor, weight]
        HashMap<Integer, List<int[]>> adjList = new HashMap<>();
        // construct the adjList
        for (List<Integer> edge : edges) {
            adjList.computeIfAbsent(
                    edge.get(0), x -> new ArrayList<>()
                ).add(new int[] {edge.get(1), edge.get(2)});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[] {src, 0}); // [node, dist to reach it]
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currNode = curr[0];
            int currDist = curr[1];
            // if there is already a path that is shorter
            // then we already travered it and we don't need to look at it again
            if (currDist > shortestDis.getOrDefault(currNode, Integer.MAX_VALUE)) {
                continue;
            }

            shortestDis.put(currNode, currDist);
            // does not have neighbors so not in the hashmap;
            if (!adjList.containsKey(currNode)) {
                continue;
            }
            // add the neighbors
            for (int[] edge : adjList.get(currNode)) {
                int neighborNode = edge[0];
                int distanceToNeighbor = edge[1] + currDist;
                pq.offer(new int[] {neighborNode, distanceToNeighbor});
            }
        }
        for (int i = 0; i < n; i++) {
            if (!shortestDis.containsKey(i)) {
                shortestDis.put(i, -1);
            }
        }
        return shortestDis;

    }  
}
