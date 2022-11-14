import utils.Node;
import utils.TreeNode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Main
 *
 * @author xinyuxinyuan
 * @since 2022/5/22
 */
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str;
        while ((str = br.readLine()) != null) {
        }
    }

    public static void test() {
        int intValue = 0;
        char charValue = 'a';
        Node nodeValue = new Node();
        String stringValue = "start";
        int[] ints = new int[intValue];
        String[] strings = new String[intValue];
        int[][] matrix = new int[intValue][intValue];
        TreeNode treeNodeValue = new TreeNode(intValue);
        List<List<String>> matrixList = new ArrayList<>();

        ISolution solution = new Solution();

        System.out.println(solution.jump(ints));
        System.out.println(solution.candy(ints));
        System.out.println(solution.canJump(ints));
        System.out.println(solution.threeSum(ints));
        System.out.println(solution.minMoves2(ints));
        System.out.println(solution.divideArray(ints));
        System.out.println(solution.fizzBuzz(intValue));
        System.out.println(solution.calPoints(strings));
        System.out.println(solution.singleNumber(ints));
        System.out.println(solution.missingNumber(ints));
        System.out.println(solution.isBoomerang(matrix));
        System.out.println(solution.heightChecker(ints));
        System.out.println(solution.numTilings(intValue));
        System.out.println(solution.findDuplicates(ints));
        System.out.println(solution.repeatedNTimes(ints));
        System.out.println(solution.minimumSum(intValue));
        System.out.println(solution.countHillValley(ints));
        System.out.println(solution.countPrimes(intValue));
        System.out.println(solution.maximumWealth(matrix));
        System.out.println(solution.levelOrder(nodeValue));
        System.out.println(solution.majorityElement(ints));
        System.out.println(solution.reachNumber(intValue));
        System.out.println(solution.interpret(stringValue));
        System.out.println(solution.sortedArrayToBst(ints));
        System.out.println(solution.isPowerOfTwo(intValue));
        System.out.println(solution.fallingSquares(matrix));
        System.out.println(solution.magicalString(intValue));
        System.out.println(solution.fourSum(ints, intValue));
        System.out.println(solution.minDepth(treeNodeValue));
        System.out.println(solution.islandPerimeter(matrix));
        System.out.println(solution.hammingWeight(intValue));
        System.out.println(solution.numUniqueEmails(strings));
        System.out.println(solution.trailingZeroes(intValue));
        System.out.println(solution.findPairs(ints, intValue));
        System.out.println(solution.minimumMoves(stringValue));
        System.out.println(solution.invertTree(treeNodeValue));
        System.out.println(solution.levelOrder(treeNodeValue));
        System.out.println(solution.readBinaryWatch(intValue));
        System.out.println(solution.parseBoolExpr(stringValue));
        System.out.println(solution.countSegments(stringValue));
        System.out.println(solution.isSymmetric(treeNodeValue));
        System.out.println(solution.splitArraySameAverage(ints));
        System.out.println(solution.halvesAreAlike(stringValue));
        System.out.println(solution.validIPAddress(stringValue));
        System.out.println(solution.isUnivalTree(treeNodeValue));
        System.out.println(solution.largestTriangleArea(matrix));
        System.out.println(solution.validPalindrome(stringValue));
        System.out.println(solution.hasAlternatingBits(intValue));
        System.out.println(solution.minEatingSpeed(ints, intValue));
        System.out.println(solution.longestPalindrome(stringValue));
        System.out.println(solution.sumOfLeftLeaves(treeNodeValue));
        System.out.println(solution.canPlaceFlowers(ints, intValue));
        System.out.println(solution.inorderTraversal(treeNodeValue));
        System.out.println(solution.threeSumClosest(ints, intValue));
        System.out.println(solution.findContentChildren(ints, ints));
        System.out.println(solution.preorderTraversal(treeNodeValue));
        System.out.println(solution.ambiguousCoordinates(stringValue));
        System.out.println(solution.postorderTraversal(treeNodeValue));
        System.out.println(solution.findTheWinner(intValue, intValue));
        System.out.println(solution.removeOuterParentheses(stringValue));
        System.out.println(solution.rangeBitwiseAnd(intValue, intValue));
        System.out.println(solution.addBinary(stringValue, stringValue));
        System.out.println(solution.hasPathSum(treeNodeValue, intValue));
        System.out.println(solution.uniqueMorseRepresentations(strings));
        System.out.println(solution.isAlienSorted(strings, stringValue));
        System.out.println(solution.repeatedSubstringPattern(stringValue));
        System.out.println(solution.wordPattern(stringValue, stringValue));
        System.out.println(solution.countPrimeSetBits(intValue, intValue));
        System.out.println(solution.findRepeatedDnaSequences(stringValue));
        System.out.println(solution.maxRepeating(stringValue, stringValue));
        System.out.println(solution.arrayStringsAreEqual(strings, strings));
        System.out.println(solution.canConstruct(stringValue, stringValue));
        System.out.println(solution.rotateString(stringValue, stringValue));
        System.out.println(solution.isSubsequence(stringValue, stringValue));
        System.out.println(solution.selfDividingNumbers(intValue, intValue));
        System.out.println(solution.customSortString(stringValue, stringValue));
        System.out.println(Arrays.deepToString(solution.imageSmoother(matrix)));
        System.out.println(solution.licenseKeyFormatting(stringValue, intValue));
        System.out.println(solution.findTheDifference(stringValue, stringValue));
        System.out.println(solution.findAndReplacePattern(strings, stringValue));
        System.out.println(solution.findSubstringInWraproundString(stringValue));
        System.out.println(Arrays.toString(solution.pivotArray(ints, intValue)));
        System.out.println(solution.maxConsecutiveAnswers(stringValue, intValue));
        System.out.println(solution.getAllElements(treeNodeValue, treeNodeValue));
        System.out.println(Arrays.toString(solution.bestCoordinate(matrix, intValue)));
        System.out.println(solution.countMatches(matrixList, stringValue, stringValue));
        System.out.println(Arrays.toString(solution.missingRolls(ints, intValue, intValue)));
        System.out.println(solution.nextGreatestLetter(stringValue.toCharArray(), charValue));
    }
}
