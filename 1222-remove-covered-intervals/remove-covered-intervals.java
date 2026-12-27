class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals,(a,b)->{
            if(a[0]==b[0]) return Integer.compare(b[1],a[1]);
            return Integer.compare(a[0],b[0]);
        });
        int maxEnd=0;
        int count=0;
        for(int i=0;i<n;i++){
            int start=intervals[i][0];
            int end=intervals[i][1];


            if(end>maxEnd){
                count++;
                maxEnd=end; 
            }

        }
        return count;
        
        
    }
}