class Solution {
    public String interpret(String c) {
         int n = c.length();
        // String ans = "";
        // for(int i = 0; i<n; i++){
        //     if(c.charAt(i) == '()'){
        //         ans += 'o'; 
        //     }
        //     else if(c.charAt(i) == '(al)'){
            
        //         ans += "al"; 
        //     } 
        //     else{
        //         ans += c.charAt(i);
        //     } 
        // }
        for(int i=0; i<n; i++){
          c=  c.replace("()","o");
           c= c.replace("(al)", "al");
        }
        return c;      
    }
}