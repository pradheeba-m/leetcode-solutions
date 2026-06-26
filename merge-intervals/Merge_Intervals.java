class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> lst=new ArrayList<>();
        lst.add(intervals[0]);
        for(int i=0;i<intervals.length;i++){
            if(intervals[i][0]<=lst.get(lst.size()-1)[1]){
                lst.get(lst.size()-1)[1]=Math.max(lst.get(lst.size()-1)[1],intervals[i][1]);
            }
            else{
                lst.add(intervals[i]);
            }
        }
        return lst.toArray(new int[lst.size()][2]);
    }
}