class Solution {
    public boolean rotateString(String s, String goal) {
        int n=s.length();
        int m=goal.length();
        if(m!=n){
            return false;
        }
        char c=s.charAt(0);
        for(int ind=0;ind<m;ind++){
            if(goal.charAt(ind)==c){
                StringBuilder sb= new StringBuilder();
                for(int i=ind;i<m;i++){
                    sb.append(goal.charAt(i));
                }
                for(int i=0;i<ind;i++){
                    sb.append(goal.charAt(i));
                }
                String ans=sb.toString();
                if(ans.equals(s)){
                    return true;
                }
            }
        }
        return false;
    }
}