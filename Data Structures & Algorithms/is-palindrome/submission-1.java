class Solution {
    public boolean isPalindrome(String s) {
        String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        boolean p=false;
        String rev="";
        for(int i=clean.length()-1; i>=0; i--){
            char ch= clean.charAt(i);
             rev=rev+ch;
        }
        if(rev.equals(clean)){
            p=true;
        }
        else{
            p=false;
        }
        return p;
    }
}
