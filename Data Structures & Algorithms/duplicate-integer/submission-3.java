class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> numberToCount = new HashMap<>();
        //numberToCount.put(nums[0],1);

        for(int i=0; i<nums.length; i++){
            if(numberToCount.get(nums[i])!=null){
                int val = numberToCount.get(nums[i]);
                val+=1;
                numberToCount.put(nums[i],val);
            }
            else{
                numberToCount.put(nums[i],1);
            }
        }

        for(Integer i: numberToCount.values()){
            if(i>1){
                return true;
            }
        }
        return false;
    }
}