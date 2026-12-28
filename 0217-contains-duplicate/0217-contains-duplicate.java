class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        for(int ele: nums){
            if(!hs.contains(ele)){
                hs.add(ele);
                
            }else{
            return true;
            }
        }
        return false;
    }
}