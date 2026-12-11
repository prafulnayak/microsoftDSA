import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DynamicProgram {

    /*
    All possible substring
     */

    static ArrayList<String> getAllPossibleSubString(String str){
        ArrayList<String> result = new ArrayList<>();
        result.add("");
        for(int i =0; i<str.length();i++){
            char c = str.charAt(i);
            int size = result.size();
            for(int j =0; j< size; j++){
                result.add(result.get(j)+c);
            }
        }
        return result;
    }

    /*
    Given a string find all possible combination
     */

    static ArrayList<String> getAllCombination(String str, String choose, ArrayList<String> result){
        if(str.isEmpty()){
            result.add(choose);
        }else {
            for (int i =0; i< str.length(); i++){
                Character s = str.charAt(i);
                String remaining = str.substring(0, i) + str.substring(1 +i);
                getAllCombination(remaining,choose+s, result);
            }
        }
        return result;
    }







    public static void permute(String str, String chosen) {
        if (str.isEmpty()) {
            System.out.println(chosen); // base case
        } else {
            for (int i = 0; i < str.length(); i++) {
                char c = str.charAt(i);
                // choose
                String remaining = str.substring(0, i) + str.substring(i + 1);
                System.out.println("--remaining-str:"+remaining +" chosen: "+ chosen +"  c: "+c);
                permute(remaining, chosen + c);
                // backtrack (implicit when recursion returns)
            }
        }
    }


    static int findSecondLargest(int[] arr,int n) {
        // Write your code here.
        Arrays.sort(arr);
        return arr[arr.length - n];
    }

    static int cutRod(int[] price, int n) {
        // price is 0-based array where price[k] = price of length (k+1)
        int[] dp = new int[n + 1];
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            int best = Integer.MIN_VALUE;
            System.out.println("xxxxx"+ i+ " - "+dp[i-1]);
            for (int j = 1; j <= i; j++) {
                best = Math.max(best, price[j - 1] + dp[i - j]);
                System.out.println(i+"- "+j+" -"+best + " --- "+ price[j - 1]+ "---"+ dp[i - j]);
            }
            dp[i] = best;
        }
        System.out.println("------------"+dp[n]);
        return dp[n];
    }


    // longest increasing subsequence


    static int lis(int arr[]) {
        int [] dp = new int[arr.length];
        int max =1;
        for(int i =0; i<arr.length; i++){
            dp[i] = 1;
            for(int j = i; j>= 0; j--){
                if(arr[j] < arr[i]){
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
                }
            }
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    // longest common subsequence in recursive way

    static int lcsR(String s1, String s2, int m, int n, int[][] dp) {
    if (m == 0 || n == 0) {
        return 0;
    }
    if (dp[m][n] != -1) { // Return stored result if it exists
        System.out.println("Returning dp["+m+"]["+n+"] = "+dp[m][n]);
        return dp[m][n];
    }
    if (s1.charAt(m - 1) == s2.charAt(n - 1)) {
        dp[m][n] = 1 + lcsR(s1, s2, m - 1, n - 1, dp);
    } else {
        dp[m][n] = Math.max(lcsR(s1, s2, m - 1, n, dp), lcsR(s1, s2, m, n - 1, dp));
    }
    return dp[m][n];
}


    static int lcs(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    /*
    Given an integer array nums, find a
    contigious subarray that has the largest product, and return the product.
     */

    static int maxProduct(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int maxProduct = nums[0];
        int minProduct = nums[0];
        int result = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];

            // Swap maxProduct and minProduct if current is negative
            if (current < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            // Update maxProduct and minProduct
            maxProduct = Math.max(current, maxProduct * current);
            minProduct = Math.min(current, minProduct * current);

            // Update the result
            result = Math.max(result, maxProduct);
        }

        return result;
    }

    static int ClimbingStairs(int stairNo) {
        if(stairNo <= 2){
            return stairNo;
        }

        int[] dp = new int[stairNo +1];
        dp[1] = 1;
        dp[2] = 2;
        for(int i =3; i<= stairNo ; i++){
            dp[i] = dp[i-1] + dp[i - 2];
        }
        return dp[stairNo];
    }

    /*
    You are a professional robber planning to rob houses along a street.
    Each house has a certain amount of money stashed, the only constraint
     stopping you from robbing each of them is that adjacent houses have security
      systems connected and it will automatically contact the police if two adjacent
       houses were broken into on the same night.

Given an integer array nums representing the amount of money of each house,
 return the maximum amount of money you can rob tonight without alerting the police.

     */

    static int maxRobbedAmount(int[] moneyAtHouse) {
        if(moneyAtHouse == null || moneyAtHouse.length ==0){
            return 0;
        }
        int sum =0;
        for (int i= 0; i<moneyAtHouse.length ; i +=2){
            sum += moneyAtHouse[i];
        }
        return sum;
    }

    

}
