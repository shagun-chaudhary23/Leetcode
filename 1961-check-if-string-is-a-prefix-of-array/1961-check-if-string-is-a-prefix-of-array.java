class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++){
            sb.append(words[i]);
            if(sb.length()==s.length()){
                break;
            }
            if(sb.length()>s.length()){
                return false;
            }
        }
        if(sb.length()!=s.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=sb.charAt(i)){
                return false;
            }
        }
        return true;
    }
}