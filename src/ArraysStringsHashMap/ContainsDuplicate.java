package ArraysStringsHashMap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        int[] nums2 = {1, 4, 2, 3, 4};
        int[] num1 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println(containsDup1(nums));
    }

    public static boolean containsDuplicate(int[] nums) {
        if (nums.length == 0) return false;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                return true;
            } else {
                map.put(nums[i], i);
            }
        }
        return false;
    }

    public static boolean containsDup(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int i : nums) {
            if (seen.contains(i)) {
                return true;
            } else {
                seen.add(i);
            }
        }
        return false;
    }

    public static boolean containsDup1(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int i : nums) {
            if (!seen.add(i)) {
                return true;
            }
        }
        return false;
    }
}
