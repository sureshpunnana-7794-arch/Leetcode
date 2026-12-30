class Solution {
    public int lengthOfLongestSubstring(String s) {
          Set<Character> str=new HashSet<>();
          int max=0,i=0;
          for(int j=0;j<s.length();j++){
            while(str.contains(s.charAt(j))){
               str.remove(s.charAt(i));
               i++;
            }
            str.add(s.charAt(j));
            max=Math.max(max,j-i+1);
              
          }
          return max;
    }
}