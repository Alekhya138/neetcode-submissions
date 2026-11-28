class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String>> hp = new HashMap<>();
        for(String s : strs){
            char ch[] = s.toCharArray();
            Arrays.sort(ch);
            String k = new String(ch);
            if(!hp.containsKey(k)){
                hp.put(k , new ArrayList<>());
            }
            hp.get(k).add(s);
        }
        return new ArrayList<>(hp.values());
    }
}
