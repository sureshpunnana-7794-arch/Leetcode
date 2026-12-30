class Solution {
    public boolean isPalindrome(int x) {
        if(x==0){
            return true;
        }
        int result=0;
        int   num=x;
        while(x!=0){
            result=result*10+x%10;
            x=x/10;
        }
        if(result==num&&result>0){
            return true;
        }
        else{
            return false;
        }
        
         
    }
}