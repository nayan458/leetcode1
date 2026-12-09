class Solution {
    
    private Set<String> subStrings;
    private Map<Character, Set<Character>> hm;

    public boolean matchReplacement(String s, String sub, char[][] mappings) {

      this.subStrings = new HashSet<>();
      this.hm = new HashMap<>();

      int k = sub.length();

      for (int i = 0; i <= s.length() - k; i++)
          subStrings.add(s.substring(i, i + k));

      for(char[] ch: mappings)
        hm.computeIfAbsent(ch[0], v -> new HashSet<>()).add(ch[1]);


      return subStrings.contains(sub) || checkSub(sub);
    }

    private boolean checkSub(String sub) {
      int k = sub.length();
      for(String target: subStrings) {
        for(int i = 0; i < k; i++) {
          char targetChar = target.charAt(i);
          char currChar = sub.charAt(i);
          if(currChar == targetChar || hm.getOrDefault(currChar,Collections.emptySet()).contains(targetChar))
            if(i == (k-1))
              return true;
            else
              continue;
          break;
        }
      }

      return false;
    }
}