class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {   
        int n=intervals.length;
        List<int[]>res=new ArrayList<>();
        boolean insert=false;
        
        for(int i=0;i<n;i++){
            int start=intervals[i][0];
            if(start>=newInterval[0] && !insert){
                res.add(newInterval);
                insert=true;
            }
            res.add(intervals[i]);
        }
        //edge case 
        if(!insert){
            res.add(newInterval);

        }
        List<int[]>ans=new ArrayList<>();
        int start1=res.get(0)[0];
        int end1=res.get(0)[1];
        for(int i=0;i<res.size();i++){
            int start2=res.get(i)[0];
            int end2=res.get(i)[1];
            if(end1>=start2){
                start1=start1;
                end1=Math.max(end1,end2);
                continue;
            }
            else{
                ans.add(new int[]{start1,end1});
                start1=start2;
                end1=end2;
            }
        }
        ans.add(new int[]{start1,end1});
        return ans.toArray(new int[ans.size()][]);


        
    }

}