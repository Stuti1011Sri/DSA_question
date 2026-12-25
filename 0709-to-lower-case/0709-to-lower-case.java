class Solution {
    public String toLowerCase(String s) {
      int n = s.length();
      String a= "";
      for(int i = 0; i<n; i++){
        if(s.charAt(i) <='Z' && s.charAt(i)>='A'){
            a += (char)(s.charAt(i)+32);
        }
        else{
            a += s.charAt(i);
        }
      }
      return a;  
    }
}