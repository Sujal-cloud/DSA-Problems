class Solution {
    static char shift(char ch, char x) {
      int s = x - '0';

      return (char) (ch + s);
    }
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder(s);

        for(int i=1; i<sb.length(); i+=2) {
            char shifted = shift(sb.charAt(i-1), sb.charAt(i));
            sb.setCharAt(i, shifted); 
        }

        return sb.toString();
    }
}