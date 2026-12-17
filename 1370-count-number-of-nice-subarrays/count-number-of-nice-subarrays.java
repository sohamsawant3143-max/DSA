class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n=nums.length;
        int res=0;
        int sum=0;
        
        Map<Integer,Integer>f=new HashMap<>();
        f.put(0,1);
        for(int i=0;i<n;i++){
            if(nums[i]%2==0){
                nums[i]=0;
            }
            else{
                nums[i]=1;
            }
            sum=sum+nums[i];
            int ques=sum-k;
            

            int freq=f.getOrDefault(ques,0);
            

            res+=freq;
            f.put(sum,f.getOrDefault(sum,0)+1);

            
        }
        return res;
        
    }
}