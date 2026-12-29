class Solution {
    public int lengthOfLastWord(String s) {
        
     int i = s.length() - 1;
     int count = 0;
     
     // Skip trailing space - last space skip krna
     while(i >= 0 && s.charAt(i) == ' '){
        i--;
     }

     while(i >= 0 && s.charAt(i) != ' '){
        count++;
        i--;
     }

     return count;
    }
}