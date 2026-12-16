class Solution {
    public List<String> removeComments(String[] source) {
        List<String> ans=new ArrayList<>();
        boolean inner=false;
        StringBuilder sb=new StringBuilder();
        for(String s:source){
            for(int i=0;i<s.length();i++){
                if(!inner){
                    if(i+1<s.length() && s.charAt(i)=='/' && s.charAt(i+1)=='/') break;
                    else if(i+1<s.length() && s.charAt(i)=='/' && s.charAt(i+1)=='*'){
                        inner=true;
                        i++;
                    }else{
                        sb.append(s.charAt(i));
                    }
                }else{
                    if(i+1<s.length() && s.charAt(i)=='*' && s.charAt(i+1)=='/'){
                        inner=false;
                        i++;
                    }
                }
            }
           if(!inner && sb.length()>0){
            ans.add(sb.toString());
            sb.setLength(0);
           }
        }
        return ans;
    }
}