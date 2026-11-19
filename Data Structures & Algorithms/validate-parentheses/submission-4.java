class Solution {
    public boolean isValid(String s) {

        Stack<Character> stack=new Stack<>();
        
        for(int i=0;i<s.length();i++)
        {
            Character c=s.charAt(i);

            if(c=='(' || c=='{' || c=='[')
            {
                stack.push(c);
            }
            else
            {
                if(!stack.isEmpty())
                {

                Character pe=stack.peek();
                if(pe=='(' && c==')')
                {
                    stack.pop();
                }
                else if(pe=='{' && c=='}')
                {
                    stack.pop();
                }
                else if(pe=='[' && c==']')
                {
                    stack.pop();
                }
                }
                else
                {
                  return false;
                }
                
               

            }


        }

        
            if(stack.isEmpty())
            {
                return true;
            }

            return false;
    }
}
