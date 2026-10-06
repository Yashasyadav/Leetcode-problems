class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> list=new ArrayList<>();
        if(nums.length == 0) return list;
        int i=0;
        int st =nums[0];
        int ed;
        
        while(i<nums.length){
            if(i < nums.length - 1 && nums[i]==nums[i+1]-1){
                i++;
            }
            else{
                if(nums[i]==st){
                    list.add(String.valueOf(st));
                    if (i < nums.length - 1) {
                        st = nums[i + 1];
                    }
                    i++;
                }
                else{
                    ed=nums[i];
                    list.add(st+"->"+ed);
                    if (i < nums.length - 1) {
                        st = nums[i + 1];
                    }
                    i++;
                }
            }
        }
        return list;
    }
}