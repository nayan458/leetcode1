class Solution {
    Map<Integer, Set<Integer>> hm; // number, index

    public int[] arrayChange(int[] nums, int[][] operations) {
      this.hm = new HashMap<>();
      
      for(int i = 0; i < nums.length; i++)
        hm.computeIfAbsent(nums[i], k -> new HashSet<>()).add(i);
      
      for(int[] operation: operations) {
        int from = operation[0];
        int to = operation[1];

        Set<Integer> indexs = hm.get(from);
        hm.remove(from);
        hm.computeIfAbsent(to, k -> new HashSet<>()).addAll(indexs);
      }

      for(Map.Entry<Integer, Set<Integer>> entry: hm.entrySet()) {
        Set<Integer> indexs = entry.getValue();
        int value = entry.getKey();
        if(nums[indexs.iterator().next()] == value)
            continue;
        for(int index: indexs)
          nums[index] = value;
      }

      return nums;
    }
}