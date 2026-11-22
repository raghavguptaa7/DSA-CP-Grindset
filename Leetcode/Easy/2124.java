class Solution {
    public boolean checkString(String s) {
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a' && count!=0){
                return false;
            }if(s.charAt(i)=='b') count++;
        }
        return true;
    }
}