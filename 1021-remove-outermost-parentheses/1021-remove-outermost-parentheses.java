class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder sb= new StringBuilder();
        int n=s.length();
        int op=0;
        int cl=0;
        int start=0;
        for(int i=0;i<n;i++){
            char br=s.charAt(i);
            if(br=='('){
                op++;
            }else{
                cl++;
            }
            if(op==cl){
                sb.append(s.substring(start+1,i));
                op=0;
                cl=0;
                start=i+1;
            }
        }
        return sb.toString();
    }
}