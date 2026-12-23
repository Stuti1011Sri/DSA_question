class Solution {
    public String defangIPaddr(String address) {
        int n = address.length();
        String str = "";
        for(int i =0; i<n; i++){
            if(address.charAt(i)== '.'){
               str +="[.]";

            }
            else{
                str += address.charAt(i);
            }
        }
        return str;
        // or simply return address.replace(".", "[.]");
    }
}