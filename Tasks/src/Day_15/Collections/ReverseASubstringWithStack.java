package Day_15.Collections;

import java.util.Stack;

public class ReverseASubstringWithStack {
    public static void main(String[] args) {
        String s = "we will work on java";
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch!=' '){
                st.push(ch);
                if(i==s.length()-1){
                    while(!st.isEmpty()){
                        System.out.print(st.pop());
                    }
                }
            }else{
                while(!st.isEmpty()){
                    System.out.print(st.pop());
                }
                System.out.print(" ");
            }
        }
    }
}
