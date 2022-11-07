package contest;

import java.util.HashSet;
import java.util.Set;

/**
 * PACKAGE_NAME.contest.Contest
 *
 * @author xinyuxinyuan
 * @since 2022/11/6 11:25
 */
public class ContestImpl implements Contest {
    @Override
    public int[] applyOperations(int[] nums) {
        int length = nums.length;
        for (int i = 0; i < length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i + 1] = 0;
                nums[i] = nums[i] * 2;
            }
        }
        int zero = 0;
        for (int i = 0; i < length; i++) {
            while (nums[zero] != 0) {
                zero++;
            }
            if (zero > i) {
                i = zero;
            } else if (nums[i] != 0 && zero < i) {
                nums[zero++] = nums[i];
                nums[i] = 0;
            }
        }
        return nums;
    }

    @Override
    public long maximumSubarraySum(int[] nums, int k) {
        long max = 0;
        int length = nums.length;
        for (int i = 0; i < length + 1 - k; i++) {
            long sum = 0;
            Set<Integer> distinct = new HashSet<>();
            for (int j = 0; j < k; j++) {
                int val = nums[i + j];
                if (distinct.contains(val)) {
                    sum = 0;
                    break;
                }
                distinct.add(val);
                sum += val;
            }
            max = Math.max(max, sum);
        }
        return max;
    }
}
