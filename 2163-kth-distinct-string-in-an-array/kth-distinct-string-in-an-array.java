class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();

        for(int i=0; i<arr.length; i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
                
            
        }
        int count = 0;
        for(String a : map.keySet()){
           if(map.get(a) == 1){
            count ++;
            if(k == count){
                return a;
            }
           } 
        }
        return "";
    }
}