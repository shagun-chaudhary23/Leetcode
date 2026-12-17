class Solution {
    public int majorityElement(int[] nums) {
        // for O(1) linear time complexity
        // int n=nums.length;
        // Arrays.sort(nums);
        // return nums[n/2];
        int maxcount=0;
        int maxele=nums[0];
        Map<Integer, Integer> map=new HashMap<>();
        for(int n:nums){
            int count=map.getOrDefault(n,0)+1;
            map.put(n,count);
            if(count>maxcount){
                maxcount=count;
                maxele=n;
            }
        }
        return maxele;
    }
}