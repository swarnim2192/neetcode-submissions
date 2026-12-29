class Solution {
    public int[] getConcatenation(int[] nums) {
       int n = nums.length;
       int[] ans =new int[2*n];
       for(int k=0; k<nums.length; k++){
        ans[k]=nums[k];
        ans[k+n]=nums[k];
       }
       return ans;
    }
}