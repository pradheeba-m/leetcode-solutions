class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int s=0,w=0;
        for(int i=0;i<cardPoints.length;i++){
            s+=cardPoints[i];
        }
        if(k==cardPoints.length){
            return s;
        }
        for(int i=0;i<cardPoints.length-k;i++){
            w+=cardPoints[i];
        }
        int m=w;
        for(int i=cardPoints.length-k;i<cardPoints.length;i++){
            w+=cardPoints[i]-cardPoints[i-cardPoints.length+k];
            m=Math.min(m,w);
        }
        return s-m;
    }
}