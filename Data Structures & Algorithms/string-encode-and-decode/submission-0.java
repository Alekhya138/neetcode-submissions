class Solution {

    public String encode(List<String> strs) {
        
        StringBuilder sb = new StringBuilder();
        for(String x : strs){
            sb.append(x.length()).append('#').append(x);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> al = new ArrayList<>();
        int i=0;
        while(i < str.length()){
            int j=i;
            while(str.charAt(j) != '#'){
                j +=1;
            }
                int len = Integer.parseInt(str.substring(i , j));
                String word = str.substring(j+1 , j+1+len);
                al.add(word);
                i = j + 1 + len;
            
        }
       return al;
    }
}
