class Solution {
    public boolean hasDuplicate(int[] nums) {
        List<Integer> list = new ArrayList<>();

        for(int n : nums){
            if(!list.contains(n)){
                list.add(n);
            }else{
                return true;
            }
        }

        return false;
    }
}