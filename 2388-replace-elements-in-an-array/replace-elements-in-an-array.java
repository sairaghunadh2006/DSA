import java.util.*;
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> m = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            m.put(nums[i],i);
        }
        for(int[] a : operations){
            int o_v = a[0];
            int n_v = a[1];
            int index = m.get(o_v);
            m.remove(o_v);
            m.put(n_v,index);
            nums[index] = n_v;
        }
        return nums;
    }
}