class Solution {
    public void reverseString(char[] s) {
        Deque<Character>stack=new ArrayDeque<>();
        int n=s.length;
        for(int i=0;i<n;i++){
            stack.push(s[i]);
        }
        
        int i=0;
        while(!stack.isEmpty()){
            s[i++]=stack.pop();

        }

    }
}