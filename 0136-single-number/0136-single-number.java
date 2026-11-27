
import java.util.HashSet;

class Solution {
    public int singleNumber(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {

            if (!set.contains(nums[i])) {
                set.add(nums[i]);
            }
            else {
                set.remove(nums[i]);
            }
        }
        return set.iterator().next();
    }
}
