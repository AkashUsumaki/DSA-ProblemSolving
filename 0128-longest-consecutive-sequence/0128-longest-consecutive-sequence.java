class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> map = new HashSet<>();
        for(int i:nums){
            map.add(i);
        }
        int longest =0;
        for(int num:map){
        if(!map.contains(num-1)){
            int cur =num;
        int len =1;
        while(map.contains(cur+1)){
            cur++;
            len++;
        }
        longest = Math.max(longest,len);
        }
        }
        return longest;
    }
}