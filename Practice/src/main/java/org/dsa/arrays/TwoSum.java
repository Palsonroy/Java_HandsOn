package org.dsa.arrays;

import java.util.Arrays;
import java.util.HashMap;

//input=[1,8,15,2,5]; target=13;  output=[1,4] #index values
//
public class TwoSum {
    static int[] sum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (map.containsKey(diff)) {
                return new int[]{map.get(diff), i};
            }
            map.put(nums[i],i);
        }
        return null;
    }
    public static void main(String[] args) {
        int[] nums={1,8,15,2,5};
        int target=13;
        int[] sum = sum(nums, target);
        System.out.println(Arrays.toString(sum));

    }
}
