class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans= new int[2];
       for(int k=0; k<nums.length-1;k++){
        for (int i=k+1; i<nums.length; i++){
            if ((nums[k]+nums[i])==target){
                ans[0]=k;
                ans[1]=i;
                return ans; 
            }
        }
       }
       return ans;
    }
}
