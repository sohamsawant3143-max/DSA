class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n=nums.length;
        int sum=nums[0];
        int maxSum=nums[0],currMax=nums[0];
        int minSum=nums[0],currMin=nums[0];
        int ans=nums[0];
        for(int i=1;i<n;i++){
            currMax=Math.max(nums[i],currMax+nums[i]);
            maxSum=Math.max(maxSum,currMax);
            currMin=Math.min(nums[i],currMin+nums[i]);
            minSum=Math.min(minSum,currMin);
            sum=sum+nums[i];
        }
        if(maxSum<0) return maxSum;
        return Math.max(maxSum,sum-minSum);
        

        
    }
}