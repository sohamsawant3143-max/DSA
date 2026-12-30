class Solution {
    public void reverseString(char[] s) {
        int i=0;
        int j=s.length-1;
        while(i<j){
            char leftChar=s[i];
            char rightChar=s[j];
            s[i]=rightChar;
            s[j]=leftChar;
            i++;
            j--;
        }
        
    }
}