class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int n = items.size();
        int c =0;
        int index =0;
        if(ruleKey.equals("tpye")){
            index = 0;
        }
        else if(ruleKey.equals("color")){
            index = 1;
        }
        else if(ruleKey.equals("name")){
            index = 2;
        }
        for(int i =0; i<n; i++){
    
            if(ruleValue.equals(items.get(i).get(index))){
                c++;
            
           }
        }
        return c;
    }
}