class Solution {
    public String solveEquation(String equation) {
        int x=0,val=0,sing=0,curr=0,eq=0;
        boolean has=false;
        for(char ch : equation.toCharArray()){
            if(ch==' ') continue;
            if(ch=='+'){
                if(eq==0){
                    if(sing==0){
                        curr*=-1;
                        val+=curr;
                    }else val+=curr;
                    
                }else{
                    if(sing==0) val+=curr;
                    else val+=(curr*-1);
                }
                sing=0;
                curr=0;
                has=false;
            }else if(ch=='-'){
               if(eq==0){
                    if(sing==0){
                        curr*=-1;
                        val+=curr;
                    }else val+=curr;
                    
                }else{
                    if(sing==0) val+=curr;
                    else val+=(curr*-1);
                }
                sing=1;
                curr=0;
                has=false;
            }else if(ch=='x'){
                if(!has) curr=1;
                 if(eq==1){
                    if(sing==0){
                        curr*=-1;
                       x+=curr;
                    }else x+=curr;
                    
                }else{
                    if(sing==0) x+=curr;
                    else x+=(curr*-1);
                }
                sing=0;
                curr=0;
                has=false;
            }else if(ch=='='){
                 if(sing==0){
                        curr*=-1;
                        val+=curr;
                    }else val+=curr;
                    eq=1;
                    curr=0;
                    sing=0;
                    has=false;
            }
            else{
                curr=(curr*10)+(ch-'0');
                has=true;
            }
        }
        if(curr!=0){
            if(sing==0) val+=curr;
            else val+=(curr*-1);
        }
        if(x==0){
            if(val==0) return "Infinite solutions";
            return "No solution";
        }
        int ans=val/x;
        String an="x="+ans;
        return an;
    }
}