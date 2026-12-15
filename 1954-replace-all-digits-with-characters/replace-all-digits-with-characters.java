class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(ch>='0'&&ch<='9'){
                int count=ch-'0';
                char prev=s.charAt(i-1);
                char newChar=(char)(prev+count);
                sb.setCharAt(i,newChar);
            }
        }
        return sb.toString();
    }
}