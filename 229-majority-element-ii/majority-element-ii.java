class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        Map<Integer , Integer> map =  new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            int count =  map.getOrDefault(nums[i],0);
            map.put(nums[i],++count);
        }
        for(int key : map.keySet()){
            int val = map.get(key);
            if(val > nums.length / 3 ){
                arr.add(key);
            }
        }
        return arr;  
    }
}