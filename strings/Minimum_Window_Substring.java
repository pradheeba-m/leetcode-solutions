class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()){
            return "";
        }
        HashMap<Character,Integer> need=new HashMap<>();
        for(char c:t.toCharArray()){
            need.put(c,need.getOrDefault(c,0)+1);
        }
        HashMap<Character,Integer> window=new HashMap<>();
        int minLen=Integer.MAX_VALUE,start=0,l=0,required=need.size(),formed=0;
        for(int r=0;r<s.length();r++){
            char cc=s.charAt(r);
            window.put(cc,window.getOrDefault(cc,0)+1);
            if(need.containsKey(cc) && need.get(cc).intValue()==window.get(cc).intValue()){
                formed++;
                while(formed==required){
                    if(r-l+1<minLen){
                        start=l;
                        minLen=r-l+1;
                    }
                    window.put(s.charAt(l),window.get(s.charAt(l))-1);
                    if(need.containsKey(s.charAt(l)) && need.get(s.charAt(l)).intValue()>window.get(s.charAt(l)).intValue()){
                        formed--;
                    }
                    l++;
                }
            }
        }
        return minLen==Integer.MAX_VALUE?"":s.substring(start,start+minLen);
    }
}