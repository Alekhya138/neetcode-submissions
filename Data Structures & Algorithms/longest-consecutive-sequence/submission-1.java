class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> h = new HashSet();
        for(int i=0;i<nums.length;i++){
              h.add(nums[i]);
           }
           int max =0;
           
       for(int x : h){
        if(!h.contains(x-1)){
            int curr = x ;
            int count =1;
            while(h.contains(curr +1)){
                count +=1;
                curr +=1;
            }
            max = Math.max(max , count);
        }
       }
       return max;
    }
}
