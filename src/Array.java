import java.util.*;
import java.util.stream.IntStream;

import static java.lang.Math.abs;


public class Array {

    /*
    Given an integer array nums, rotate the array to the right by k
    steps, where k is non-negative.
     */

    static void rotateArray(int[] nums, int n) {
        //1234567
        int k = nums.length - n+1;
        reverseArray(nums, k-1, nums.length -1);
        reverseArray(nums, 0, k-2);
        reverseArray(nums, 0, nums.length -1);
        System.out.println("--------------");
        Arrays.stream(nums).forEach(System.out::println);
        System.out.println("---------------");

    }
    static void reverseArray(int[] nums, int start, int end){
        while (start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        Arrays.stream(nums).forEach(System.out::print);
        System.out.println();
    }

    /*
    Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

    The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

    You must write an algorithm that runs in O(n) time and without using the division operation.
     */

    static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        // Step 1: Calculate prefix products
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }
        Arrays.stream(answer).forEach(System.out::println);

        // Step 2: Calculate suffix products and multiply with prefix products
        int suffixProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffixProduct;
            suffixProduct *= nums[i];
        }
        System.out.println();
        Arrays.stream(answer).forEach(System.out::println);
        return answer;
    }
    /*
    Given an array of integers nums containing n + 1 integers where
    each integer is in the range [1, n] inclusive.

    There is only one repeated number in nums, return this repeated
    number.

    You must solve the problem without modifying the array nums and
    using only constant extra space.
     */

    static int findDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }
        return -1;
    }

    static int[] subArrayRequiredSum(int[] arr, int sum){
        int[] result = new int[]{-1, -1};
        int start = 0;
        int end = 0;
        int rSum = 0;
        while (start < arr.length && end < arr.length){
            if(rSum == sum){
                return new int[]{start, end-1};
            }else if(rSum < sum){
                rSum = rSum + arr[end];
                end++;
            }else {
                rSum = rSum - arr[start];
                start++;
            }
        }
        return result;
    }

    //prefix sum logic
    static int[] sumOfTwoElement(int[] arr, int n){ //2,3,4,5
        int[] result = new int[]{0,0,-1};
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for(int i =0; i< arr.length; i++) {
            hashMap.put(arr[i], i);
            if(hashMap.containsKey(n-arr[i])){
                return new int[]{hashMap.get(n-arr[i]), i, n};
            }
        }
        // (2-0),(3-1),(4-2),(5-3)
//        for(int i =0; i< arr.length; i++) {
//            if(hashMap.containsKey(n-arr[i])){
//                return new int[]{hashMap.get(n-arr[i]), i, n};
//            }
//        }
        return result;
    }

    static int[] prefixSum(int[] arr){
        return IntStream.range(1, arr.length)
                .map(i -> arr[i] = arr[i] + arr[i-1]).toArray();
    }

    static int[] shiftLeft(int[] arr, int shiftBy){
//        int[] nr = new int[arr.length];
//        for(int i =0; i<nr.length; i++){
//            nr[i] = arr[(shiftBy + i) % nr.length];
//        }
//        return nr;
        return IntStream.range(0, arr.length)
                .map(i-> arr[(shiftBy +i) % arr.length]).toArray();
    }

    /*
    Reverse an array
     */

    static int[] reverseArray(int[] arr){
        int start = 0;
        int end =arr.length -1;
        int temp =0;
        while (start < end){
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }

    /*
    sqrt till 2 decimal precession
     */

    static double sqrtP(double n, double pres){
        double start = 0;
        double end = n+1;
        double mid = (start + end) / 2.0;
        while(start<= end){
            mid = (start + end) / 2.0;
            if(abs(mid * mid - n )< pres){
                return mid;
            } else if( mid * mid < n) {
                start = mid + pres;
            } else {
                end = mid - pres;
            }
        }
        return -1.0;
    }

    /*
    Sq.rt
     */

    static int sqrt(int n){
        int l =0;
        int r =n;
        int mid = 0;
        while (l<=r){
            mid = (l+r)/2;
            if(mid * mid == n){
                return mid;
            }else if(mid * mid < n){
                l = mid +1;
            }else{
                r = mid-1;
            }
        }
        return -1;
    }

    /*
    lastOccurrence
     */
    static int lastOccurrence(int[] arr, int searchValue) {
        int start = 0;
        int end = arr.length - 1;
        int mid = 0;
        int lastOccurrence = -1;
        while (start <= end) {
            mid = (start + end) / 2;
            if (arr[mid] == searchValue) {
                lastOccurrence = mid;
                start = mid + 1;
            } else if (searchValue < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return lastOccurrence;
    }

    /*
    First firstOccurrence
     */
    static int firstOccurrence(int[] arr, int searchValue) {
        int start = 0;
        int end = arr.length - 1;
        int mid = 0;
        int firstOccurrence = -1;
        while (start <= end){
            mid = (start + end) / 2;
            if(arr[mid] == searchValue) {
                firstOccurrence = mid;
                end = mid -1 ;
            }else if(searchValue < arr[mid]) {
                end = mid -1;
            } else {
                start = mid + 1;
            }
        }
        return firstOccurrence;
    }
    /*
    Binary search
     */

    static int binarySearch(int[] arr, int searchValue) {
        int start = 0;
        int end = arr.length -1; // use -1 for 0 based index + condition should be start <= end for 1 based index use end =  arr.length & condition should be start < end
        int mid = 0;
        while(start<= end){
            mid = (start + end) / 2;
            if(arr[mid] == searchValue){
                return mid;
            }else if(searchValue < arr[mid]){
                end = mid -1;
            }else {
                start = mid + 1;
            }
        }
        return -1;
    }

    /*
    Rain trapping water
     */
    static int trappingRainWater(int[] arr){
        int[] leftMax = new int[arr.length];
        int[] rightMax = new int[arr.length];

        int lMax = Integer.MIN_VALUE;
        for(int i= 0; i<arr.length; i++){
            lMax = leftMax[i] = Math.max(lMax, arr[i]);
            System.out.print(" "+leftMax[i]);
        }
        System.out.println();
        int rMax = Integer.MIN_VALUE;
        for(int i = arr.length -1; i >= 0 ; i--){
            rMax = rightMax[i] = Math.max(rMax, arr[i]);
            System.out.print(" "+rightMax[i]);
        }
        System.out.println();

        int ans = 0;
        for(int i =1; i <=arr.length-1; i++){
            ans = ans + (Math.min(leftMax[i], rightMax[i]) - arr[i]);
        }
        return ans;
    }

    private static void fillArray(int[] arr, int[] leftMax, int[] rightMax) {

    }

    /*
    You are given an array of prices where prices[i] is the price
    of a given stock on an ith day. You want to maximise your profit by choosing a
    single day to buy one stock and choosing a different day in the future to sell that stock.
    Return the maximum profit you can achieve from this transaction.
    If you cannot achieve any profit, return 0.
     */

    static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }
        int left = 0;
        int right =0;
        int minPrice = prices[0];
        int maxProfit = 0;
        for(int i =1; i< prices.length; i++){
            int diff = prices[i] - minPrice;
            if(diff > maxProfit){
                maxProfit = diff;
            }else {
                if(prices[i] < minPrice){
                    minPrice = prices[i];
                }
            }
        }

        return maxProfit;
    }

    /*
    Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:
0 <= a, b, c, d <n
a, b, c, and d are distinct.
nums[a] + nums[b] + nums[c] + nums[d]
== target

     */
    static List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue; // skip duplicates for i
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue; // skip duplicates for j
                int left = j + 1;
                int right = n - 1;
                while (left < right) {
                    int sum = nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++; // skip duplicates for left
                        while (left < right && nums[right] == nums[right - 1]) right--; // skip duplicates for right
                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    /*
    Given an array nums with n objects colored red, white, or blue,
    sort them in-place so that objects of the same color are adjacent,
    with the colors in the order red, white, and blue.
    Google
     */
    static void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length -1;
        while(mid <= high) {
            if(nums[mid] == 0) {
                // swap mif and low and increment low and mid
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                low++;
                mid++;
            }else if(nums[mid] == 1) {
                mid++;
            } else {
               // swap high with mid and decrement high
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
        System.out.println(Arrays.toString(nums));
    }
    /*
    Given an array of integers and an integer target, return indices of the two numbers such that they add up to target.
     Google, Meta
     */

    static List<Integer> getIndicesOfTwo(int[] nums, int target){
        HashMap<Integer, Integer> hashMap = new LinkedHashMap<>();
        for(int i= 0; i < nums.length ; i++){
            hashMap.put(nums[i], i);
        }
        List<Integer> result = new ArrayList<>();
        for( int i =0; i< nums.length; i ++){
            if(hashMap.containsKey(target - nums[i]) && hashMap.get(target - nums[i]) != i){
                result.add(i);
                result.add(hashMap.get(target - nums[i]));
                return result;
            }
        }
        return result;
    }

    /*
    Given an integer array nums, find the subarray with the largest sum, and return its sum.
     Meta, Amazon
     */

    static Integer maxValueSubArray(int[] nums) { //-2,1,-9,4,-1,2,1,-5,4
       if(nums == null || nums.length == 0){
           return 0;
       }
        int maxValue = nums[0];
        int currentSum =0;

        for(int num  : nums) {
            currentSum = currentSum + num;
            maxValue = Math.max(currentSum, maxValue);

            if(currentSum < 0) {
                currentSum =0;
            }
        }
        return maxValue;
    }

    static int[] maxValueSubArrayWithIndices(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[]{-1, -1, 0}; // Return -1 indices and 0 sum for empty input
        }
        int maxValue = nums[0];
        int stattIndex = 0;
        int endIndex =0;
        int temp =0;
        int currentSum = 0;
        for(int i =0; i< nums.length ; i++) { //5, 6, 7, 8, 9
            currentSum += nums[i]; // 1 -2, 4, 3, 5, 6, 1, 5
            if(currentSum > maxValue){
                maxValue = currentSum; //  1 4 5 6
                stattIndex = temp; // 1 3 3 3
                endIndex = i; // 1 3 5 6
            }
            if(currentSum < 0) {
                currentSum = 0;
                temp = i +1; // i =0 ,2 t=3,
            }
        }
        return new int[]{stattIndex, endIndex, maxValue}; //{-2, 1, -3, 4, -1, 2, 1, -5, 4}
    }

    /*
    Problem: Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
    You may assume that each input would have exactly one solution, and you may not use the same element twice.
    You can return the answer in any order.

    Example 1:
    Input: nums = [2,7,11,15], target = 9
    Output: [0,1]
    Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].

    Input: nums = [3,2,4], target = 6
    Output:  [1,2]

    Input: nums = [3,3], target = 6
    Output: [0,1]

    Constraints:

    2 <= nums.length <= 10^4
    -10^9 <= nums[i] <= 10^9
    -10^9 <= target <= 10^9
    Only one valid answer exists.

     */

    static int[] maximumValueSubArray(int[] nums) { //{-2, 1, -3, 4, -1, 2, 1, -5, 4}
        int[] result = new int[]{-1, -1, 0};
        if(nums == null || nums.length == 0){
            return result;
        }
        int left = 0;
        int right = 0;
        int current = nums[0];
        int maxValue = nums[0];
        for(int i =1; i< nums.length ;i++){
            current = current + nums[i];

            if(current > maxValue) {
                maxValue = current;
                right = i;
            }
            if(current < 0){
                current = 0;
                left++;
            }
        }
        return new int[]{left, right, maxValue};
    }

    static int[] twoSum(int[] nums, int targets) {
        HashMap<Integer, Integer> hashMap = new LinkedHashMap<>();
        for(int i =0; i <nums.length; i++){
            hashMap.put(nums[i], i);
        }

        for(int i =0; i <nums.length; i++){
            if(hashMap.containsKey(targets -nums[i])){
                return new int[]{i, hashMap.get(targets -nums[i])};
            }
        }
        return new int[]{-1, -1};
    }

    /*
    Problem: You are given an array prices where prices[i] is the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.

Example 1:
Input: prices = [7,1,5,3,6,4]
Output:  5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.


Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transactions are done and the max profit = 0.
     */

    static int maxProfitOftheDay(int[] prices) {
        if(prices == null || prices.length < 2){
            return 0;
        }
        int minPrice = prices[0];
        int maxProfit = 0;
        for(int i =1; i < prices.length; i++){
            if(prices[i] < minPrice){
                minPrice = prices[i];
            } else {
                maxProfit = Math.max(maxProfit, prices[i] - minPrice);
            }
        }
        return maxProfit;
    }


    /*
    Problem: Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
     */
    static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> hashSet = new HashSet<>();
        for(int i: nums) {
            if (hashSet.contains(i)){
                return true;
            }
        }
        return false;
    }

    /*
    Problem: Given two strings s and t of lengths m and n respectively, return the minimum window substring of s such that every character in t (including duplicates) is included in the window. If there is no such substring, return the empty string "".

The testcases will be generated such that the answer is unique.

Example 1:

Code
Input: s = "ADOBECODEBANC", t = "ABC"
Output:  "BANC"
Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.

  Input: s = "a", t = "a"
Output: "a"
Explanation: The entire string s is the minimum window.
     */

    static String minWindow(String s, String t) {
        if(s == null || t == null || s.length() < t.length()){
            return "";
        }
        HashMap<Character, Integer> tMap = new HashMap<>();
        for( Character c: t.toCharArray()){
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }
        int left = 0;
        int right = 0;
        int required = tMap.size();
        int formed =0;
        int minLen = Integer.MAX_VALUE;
        int startIndex = 0;

        HashMap<Character, Integer> windowMap = new HashMap<>();

        while(right < s.length()) {
            Character c1 = s.charAt(right);
            windowMap.put(c1, windowMap.getOrDefault(c1, 0) + 1);

            if (tMap.containsKey(c1) && tMap.get(c1).intValue() == windowMap.get(c1).intValue()) {
                formed++;
            }

            while(formed == required && left <= right) {
                Character c2 = s.charAt(left);

                if(right - left + 1 < minLen) {
                    minLen = right - left +1;
                    startIndex = left;
                }

                windowMap.put(c2, windowMap.get(c2) -1);
                if (tMap.containsKey(c2) && windowMap.get(c2).intValue() < tMap.get(c2).intValue()) {
                    formed--;
                }
                left++;
            }

            right++;
        }
        return minLen == Integer.MAX_VALUE ? "aa" : s.substring(startIndex, startIndex + minLen);
    }

    static List<List<Integer>> subsetsBacktracking(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backTracking(result, current, nums, 0);
        return result;
    }

    private static void backTracking(List<List<Integer>> result, List<Integer> current, int[] nums, int start) {
        result.add(current);
        for(int i =0; i<nums.length; i++) {
            current.add(nums[i]);
            backTracking(result, current, nums, i +1);
            current.remove(current.size() -1);
        }
    }

    static List<List<Integer>> getSequenceSubset(String str){ //123
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        Integer x = getIntValue(str.charAt(0));
        current.add(x);
        for(int i =1; i< str.length(); i++){
            System.out.println("x: "+ x);
            if(x + 1 == getIntValue(str.charAt(i))){
                current.add(getIntValue(str.charAt(i)));
            } else {
                if(current.size() > 1){
                    result.add(new ArrayList<>(current));
                }
                current.clear();
                current.add(getIntValue(str.charAt(i)));
            }
            x = getIntValue(str.charAt(i));
        }

        if(current.size() > 1){
            result.add(new ArrayList<>(current));
        }
        
        return result;
    }

    private static Integer getIntValue(char c){
        try {
            return Integer.valueOf(String.valueOf(c));
        }catch (NumberFormatException e){
            return Integer.MAX_VALUE;
        }
    }


    /*
    Given an array of integers and a value, determine if there are any two integers in the array whose sum is equal to the given value.
     */
    static boolean findSumOfTwo(int[] A, int val) {
        HashSet<Integer> hashSet = new HashSet<>();
        for (int i: A){
            hashSet.add(i);
        }
        for (int i: A){
            if(hashSet.contains(val - i)){
                return true;
            }
        }
        return false;
    }
    /*
    Given a two-dimensional array, if any element within is zero, make its whole row and column zero.
     */
    static int[][] make_zeroes(int[][] matrix) {
        HashMap<Integer, ArrayList<Integer>> hashMap = new HashMap<>();
        for (int i =0; i< matrix.length; i++){
            for(int j =0; j< matrix[i].length; j++){
                if(matrix[i][j] == 0){
                    if(hashMap.containsKey(i)){
                        hashMap.get(i).add(j);
                    }else {
                        ArrayList<Integer> arrayList = new ArrayList<>();
                        arrayList.add(j);
                        hashMap.put(i,arrayList);
                    }
                }
            }
        }

        for (Map.Entry<Integer, ArrayList<Integer>> map : hashMap.entrySet()) {
            int i = map.getKey();
            for(int j =0; j< matrix[i].length; j++){
                matrix[i][j] = 0;
            }
            for (int j:map.getValue()){
                for (int ix =0; ix< matrix.length; ix++){
                    matrix[ix][j] = 0;
                }
            }
        }
        return matrix;
    }

    static int[] findTwoElement(int arr[], int size) {
        // code here
        int i;
        System.out.print("The repeating element is ");

        for (i = 0; i < size; i++) {  //{5,6,1,2,3,7,4,4,9}
            int abs_val = abs(arr[i]);
            if (arr[abs_val - 1] > 0)
                arr[abs_val - 1] = - arr[abs_val - 1];
            else
                System.out.println(abs_val);
        }

        System.out.print("And the missing element is ");
        for (i = 0; i < size; i++) {
            if (arr[i] > 0)
                System.out.println(i + 1);
        }

        return null;
    }

    public static void rotateArrayPractice(int[] ints, int n) {
        reverseArrayPractice(ints, 0, ints.length -n-1);
        System.out.println();
        Arrays.stream(ints).forEach(System.out::print);
        System.out.println();
        reverseArrayPractice(ints, ints.length -n, ints.length -1);
        System.out.println();
        Arrays.stream(ints).forEach(System.out::print);
        System.out.println();
        reverseArrayPractice(ints, 0, ints.length -1);
        Arrays.stream(ints).forEach(System.out::print);
    }

    private static void reverseArrayPractice(int[] ints, int start, int end) {
        while (start < end ){
            int temp = ints[end];
            ints[end] = ints[start];
            ints[start] = temp;
            start++;
            end--;
        }
    }

    public boolean canBeEqual(int[] target, int[] arr) {
        Arrays.sort(target);
        Arrays.sort(arr);
        for (int i =0; i< arr.length; i++){
            if(arr[i] != target[i])
                return false;
        }
        return true;
    }

    static boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                if(word.charAt(0) == board[i][j]){
                    if(checkIfExist(i, j, 0, word, board)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean checkIfExist(int i, int j, int pos, String word, char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        // Check boundary conditions first
        if(i < 0 || i >= rows || j < 0 || j >= cols){
            return false;
        }

        // Check if we've matched the entire word
        if(pos == word.length()){
            return true;
        }

        // Check if current character matches and cell hasn't been visited
        if(word.charAt(pos) == board[i][j]) {
            // Mark cell as visited by storing original value and replacing with a marker
            char temp = board[i][j];
            board[i][j] = '#'; // Mark as visited

            // Explore all 4 directions
            boolean found = checkIfExist(i-1, j, pos+1, word, board) ||
                           checkIfExist(i+1, j, pos+1, word, board) ||
                           checkIfExist(i, j+1, pos+1, word, board) ||
                           checkIfExist(i, j-1, pos+1, word, board);

            // Backtrack: restore the original value
            board[i][j] = temp;

            return found;
        } else {
            return false;
        }
    }


}
