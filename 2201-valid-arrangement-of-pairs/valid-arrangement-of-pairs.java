// @leet imports start
import java.util.*;
import java.math.*;
// @leet imports end

// @leet start
class Solution {

    private Map<Integer, int[]> degrees;  // node indegree outdegree

    public int[][] validArrangement(int[][] pairs) {
      this.degrees = new HashMap<>();
      Map<Integer, Deque<Integer>> adjList = createGraph(pairs);
      int startNode = computeStartNode(degrees);

      List<Integer> eularPath = new ArrayList<>();

      hierholzerAlgo(startNode,eularPath,adjList);
      Collections.reverse(eularPath);

      for(int i = 0; i < pairs.length; i++) {
        pairs[i][0] = eularPath.get(i);
        pairs[i][1] = eularPath.get(i+1);
      }

      return pairs;
    }


    private void hierholzerAlgo(int node, List<Integer> eularianPath, Map<Integer, Deque<Integer>> adjList) {
        // Set<Integer> neighbors = adjList.get(node);
        
        // while (neighbors != null && !neighbors.isEmpty()) {
        //     int neighbour = neighbors.iterator().next();
        //     neighbors.remove(neighbour);
        //     hierholzerAlgo(neighbour, eularianPath, adjList);
        // }

        if(adjList.get(node) != null)
            while(!adjList.get(node).isEmpty())
                hierholzerAlgo(adjList.get(node).poll(), eularianPath, adjList);

        eularianPath.add(node);
    }

    private int computeStartNode(Map<Integer, int[]> degrees) {
      int startNode = -1;
      for(int node: degrees.keySet()) {
        int indegree = degrees.get(node)[0];
        int outdegree = degrees.get(node)[1];
        
        if((outdegree - indegree) == 1)
          return node;

        if(outdegree > 0)
          startNode = node;
      }
      return startNode;
    }

    private Map<Integer, Deque<Integer>> createGraph(int[][] pairs) {
      Map<Integer, Deque<Integer>> adjList = new HashMap<>();

      for(int[] pair: pairs) {
        adjList.computeIfAbsent(pair[0], k -> new ArrayDeque<>()).offer(pair[1]);
        degrees.computeIfAbsent(pair[0], k -> new int[2])[1]++;
        degrees.computeIfAbsent(pair[1], k -> new int[2])[0]++;
      }

      return adjList;
    }
}
// @leet end