class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if('0' <= ch && ch <= '9') {
                int num = Character.getNumericValue(ch);
                if(first == num || first == -1)
                    first = num;
                else {
                    second = Math.max(second, Math.min(first,num));
                    first = Math.max(first,num);
                }

                // System.out.println("first: " + first + " second: " + second);
            }
        }

        return second;
    }
}