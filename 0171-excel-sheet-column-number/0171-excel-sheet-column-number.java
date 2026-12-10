class Solution {
    public int titleToNumber(String columnTitle) {
        String a= columnTitle;
        int result = 0;
        int value = 0;
        for(int i = 0;i<a.length();i++){
            value = a.charAt(i)-'A'+1;
            result = result*26+value;
        }
        return result;
        
    }
}