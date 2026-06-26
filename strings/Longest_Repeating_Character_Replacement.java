class Solution {
    public int characterReplacement(String s, int k) {
        int m=0,mf=0,l=0;
        HashMap<Character,Integer> h=new HashMap<>();
        for(int r=0;r<s.length();r++){
            h.put(s.charAt(r),h.getOrDefault(s.charAt(r),0)+1);
            mf=Math.max(mf,h.get(s.charAt(r)));
            while(r-l+1-mf>k){
                h.put(s.charAt(l),h.get(s.charAt(l))-1);
                l++;
            }
            m=Math.max(m,r-l+1);
        }
        return m;
    }
}