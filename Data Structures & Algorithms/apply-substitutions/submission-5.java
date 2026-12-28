class Solution {
    public String applySubstitutions(List<List<String>> replacements, String text) {
        HashMap<String,String> map=new HashMap<>();
        for(List<String> pair:replacements){
            map.put(pair.get(0),pair.get(1));
        }

        do{
        
        StringBuilder finalText=new StringBuilder();
        String[] arr=text.split("%");
        for(String a:arr){
            if(map.containsKey(a)){
                finalText.append(map.get(a));
                continue;
            }
            finalText.append(a);
        }
        text=finalText.toString();
        }while(text.contains("%"));
        return text;
    }
}
