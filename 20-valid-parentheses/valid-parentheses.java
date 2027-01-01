class Solution {
    public boolean isValid(String s) {
        Deque<Character>stack=new ArrayDeque<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);

            if(c=='(' || c=='[' || c=='{'){
                stack.push(c);

            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                char top=stack.peek();
                if((c==')' && top!='(')||
                (c==']' && top!='[')||
                (c=='}' && top!='{')){
                    return false;
                }
                stack.pop();
            }
            
        }
        return stack.isEmpty();
        
    }
}