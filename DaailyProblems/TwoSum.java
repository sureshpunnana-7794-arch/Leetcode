class Solution {
    public int[] twoSum(int[] nums, int target) {
        int twoSum[]=new int[2];
        int n=nums.length;
        for(int i=0;i<n;i++){
           int x=nums[i];
           for(int j=1;j<n;j++){
            if(nums[i]+nums[j]==target){
                if(i!=j){
                  twoSum[0]=i;
                  twoSum[1]=j;
                  break;
                }
            }
           }
        }
        return twoSum;
        
    }
}