class Solution {
    public int countWays(int[][] ranges) {
        Arrays.sort(ranges,(a,b)->Integer.compare(a[0],b[0]));
        int n=ranges.length;
        long ways=1;
        int maxEnd=-1;
        for(int i=0;i<n;i++){
            int start=ranges[i][0];
            int end=ranges[i][1];
            if(start<=maxEnd){
                maxEnd=Math.max(maxEnd,end);
            }
            else{
                ways=(ways*2)% 1_000_000_007;

                maxEnd=end;

            
                
                
            }

        }
        return (int) ways;
        
    }
}