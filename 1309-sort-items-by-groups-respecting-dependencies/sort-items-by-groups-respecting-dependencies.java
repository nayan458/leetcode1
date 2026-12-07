import java.util.Collection;

class Solution {

    private int n, m;
    private int[] group;

    private Set<Integer> groupSet;

    private List<List<Integer>> nodeGraph = new ArrayList<>();    // node dependency graph
    private List<Set<Integer>> groupGraph = new ArrayList<>();

    private int[] inDegreeNodeGraph;
    private int[] inDegreeGroupGraph;

    private boolean flag = false;

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
      this.n = n;
      this.m = m;
      this.group = group;

      init(beforeItems);

      List<Integer> sortedGroups = topologySort(inDegreeGroupGraph, groupGraph);
      if(flag)
        return new int[0];
      List<Integer> sortedItems = topologySort(inDegreeNodeGraph, nodeGraph);
      if(flag)
        return new int[0];


      Map<Integer, List<Integer>> sortedByGroup = new HashMap<>();

      for(int item: sortedItems)
        sortedByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);

      int[] soln = new int[n];
      int i = 0;

      for(int groupId: sortedGroups) {
        if(!sortedByGroup.containsKey(groupId))
          continue;

        for(int item: sortedByGroup.get(groupId))
          soln[i++] = item; 
      }

      return soln;
    }


    private List<Integer> topologySort(
        int[] inDegrees,
        List<? extends Collection<Integer>> adjList
        )
    {

      List<Integer> sortedItems = new ArrayList<>();

      Deque<Integer> q = new ArrayDeque<>();

      for(int i = 0; i < inDegrees.length; i++)
        if(inDegrees[i] == 0)
          q.offerFirst(i);

      while(!q.isEmpty()) {
        int currNode = q.pollLast();
        sortedItems.add(currNode);
        for (int neighbour: adjList.get(currNode)) {
          inDegrees[neighbour]--;
          if(inDegrees[neighbour] == 0)
            q.offerFirst(neighbour);
        }
      }

      if(sortedItems.size() != inDegrees.length)
        flag = true;

      return sortedItems;
    }

    private void init (List<List<Integer>> beforeItems){

      for(int i = 0; i < n; i++) {
        nodeGraph.add(new ArrayList<>());
        if(group[i] == -1)
          group[i] = m++;
      }

      for(int i = 0; i < m; i++) {
        groupGraph.add(new HashSet<>());
      }

      this.inDegreeNodeGraph = new int[n];
      this.inDegreeGroupGraph = new int[m];

      for(int to = 0; to < n; to++) {
        for(int from: beforeItems.get(to)) {

          nodeGraph.get(from).add(to);

          inDegreeNodeGraph[to]++;

          int fromGroup = group[from];
          int toGroup = group[to];

          if(fromGroup != toGroup && !groupGraph.get(fromGroup).contains(toGroup)) {
            groupGraph.get(fromGroup).add(toGroup);
            inDegreeGroupGraph[toGroup]++;
          }
        }
      }
    }
}
