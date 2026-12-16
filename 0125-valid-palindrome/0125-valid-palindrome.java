class Solution {
    public boolean isPalindrome(String is) {
        String s=is.toLowerCase();
        String st="";
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                st+=s.charAt(i);
            }
        }
        System.out.println(st);
        StringBuilder sb=new StringBuilder(st);
        sb.reverse();
        String rev=sb.toString();
        System.out.println(rev);
        if(rev.equals(st)){
            return true;
        }else{
            return false;
        }
    }
}