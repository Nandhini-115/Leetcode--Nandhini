// Last updated: 08/12/2026, 11:17:34
1class Solution {                             // Stack LIFO
2    public boolean isValid(String s) {
3        Stack<Character> st=new Stack<>();
4        for(int i=0;i<s.length();i++){
5            char ch=s.charAt(i);
6            if(ch=='(' ||ch=='['|| ch=='{' )
7            st.push(ch);
8            else{
9               if(st.isEmpty()){
10                    return false;
11                }
12                char top=st.pop();
13                if(ch==')'&& top!='(' ||ch==']' && top!='[' || ch=='}' && top!='{' ){
14                    return false;
15                }
16
17
18
19            }
20        }
21        return st.isEmpty();
22    }
23}