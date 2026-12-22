class Solution {
    public String breakPalindrome(String p) {
        if(p.length()<=1) return "";
        StringBuilder sb=new StringBuilder();
        int i;
        int flag=0;
        for(i=0;i<p.length()/2;i++){
            if(p.charAt(i)!='a'){
                sb.append('a');
                flag=1;
                i++;
                break;
            }
            sb.append('a');
        }
        if(flag==0){
            for(;i<p.length();i++){
                if(i==p.length()-1)sb.append('b');
                else sb.append(p.charAt(i));
            }
        }else{
            for(;i<p.length();i++){
                sb.append(p.charAt(i));
            }
        }
        return sb.toString();

    }
}