class Solution {
    public String largestNumber(int[] nums) {
        String[] str=new String[nums.length];
        for(int i=0;i<nums.length;i++){
            str[i]=String.valueOf(nums[i]);
        }
        for(int i=0;i<str.length-1;i++){
            for(int j=0;j<str.length-1-i;j++){
                String s1=str[j]+str[j+1],s2=str[j+1]+str[j];
                if(s1.compareTo(s2)<0){
                    String t=str[j];
                    str[j]=str[j+1];
                    str[j+1]=t;
                }
            }
        }
        if(str[0].charAt(0)=='0'){
            return "0";
        }
        String s="";
        for(String st:str){
            s+=st;
        }
        return s;
    }
}