class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mapa = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int faltante = target - nums[i];
            
            if (mapa.containsKey(faltante)) {
                return new int[] { mapa.get(faltante), i };
            }
            
            mapa.put(nums[i], i);
        }

        return new int[] {};
    }
}