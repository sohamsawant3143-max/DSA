class Solution {
    public String removeDuplicates(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            if(sb.length()>0 && sb.charAt(sb.length()-1)==c){
                sb.deleteCharAt(sb.length()-1);
            }
            else{
                sb.append(c);
            }
        }
        return sb.toString();
        
    }
}