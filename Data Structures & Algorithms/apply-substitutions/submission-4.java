class Solution {
    public String applySubstitutions(List<List<String>> replacements, String text) {
        String finalText;
        do{
        finalText="";
        String[] arr=text.split("%");
        System.out.println(Arrays.toString(arr));
        HashMap<String,String> map=new HashMap<>();
        for(List<String> pair:replacements){
            map.put(pair.get(0),pair.get(1));
        }
        for(String a:arr){
            if(map.containsKey(a)){
                finalText+=map.get(a);
                continue;
            }
            finalText+=a;
        }
        text=finalText;
        }while(finalText.contains("%"));
        return finalText;
    }
}
