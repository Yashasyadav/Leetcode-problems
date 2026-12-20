class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int small=0;
        int equ=0;
        
        for(int i=0;i<nums.length;i++){
            if(nums[i]<target){
                small++;
            }
            else if(nums[i]==target){
                equ++;
            }
        }
        List<Integer> res = new ArrayList<>();
        for(int i=small;i<small+equ;i++){
            res.add(i);
        }
        return res;
    }
}