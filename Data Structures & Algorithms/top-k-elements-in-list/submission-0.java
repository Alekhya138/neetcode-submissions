class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> hp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hp.put(nums[i] , hp.getOrDefault(nums[i] , 0) + 1);
        }
        ArrayList<Integer> al = new ArrayList<>(hp.keySet());
        al.sort((a,b) -> hp.get(b) - hp.get(a));
        int res[] = new int[k];
        for(int i=0;i<k;i++){
            res[i] = al.get(i);
        }
        return res;
    }
}
