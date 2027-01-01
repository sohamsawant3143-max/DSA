class Solution {
    public String removeDuplicates(String s) {
        int n=s.length();
        Deque<Character>stack=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
                continue;
            }
            if(stack.peek()==s.charAt(i)){
                stack.pop();
                continue;
            }
            stack.push(s.charAt(i));
        }
        StringBuilder res=new StringBuilder();
        while(!stack.isEmpty()){
            res.append(stack.pop());
            

        }
        return res.reverse().toString();
        
    }
}