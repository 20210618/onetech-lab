package contest;

/**
 * PACKAGE_NAME.IContest
 *
 * @author xinyuxinyuan
 * @since 2022/11/6 11:25
 */
public interface Contest {
    /**
     * 6229. 对数组执行操作
     *
     * @param nums 一个下标从 0 开始的数组 nums，数组大小为 n，且由非负整数组成
     * @return 返回结果数组
     */
    int[] applyOperations(int[] nums);

    long maximumSubarraySum(int[] nums, int k);
}
