class Solution {
    public String longestCommonPrefix(String[] strs) {
       if(strs==null||strs.length==0){
        return "";
       }
       int n=strs.length;
       String prefix=strs[0];
       for(int i=1;i<n;i++){
        while(!strs[i].startsWith(prefix)){
              int m=prefix.length();
              prefix=prefix.substring(0,m-1);
              if(prefix.isEmpty()){
                return "";
              }
        }
       }
       return prefix;
        
    }
}