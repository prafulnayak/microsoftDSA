import java.util.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args){


        System.out.println(StringSource.reverseString("hello"));
        Array.rotateArrayPractice(new int[]{0,1,3,4, 5,6}, 3);
        System.out.println();
        System.out.println("-------");
        Array.rotateArray(new int[]{1,2,3,4,9,5,6,7}, 3);
        System.out.println("---------");


        int[]  nn = Array.productExceptSelf(new int[]{1,2,3,4});
        System.out.println("---------");

//        ArrayList<String> rr = DynamicProgram.getAllPossibleSubString("abcd");
//        System.out.println("-----------------------");
//        rr.forEach(System.out::println);
//        System.out.println("-----------------------");
//        System.out.println("factorial: "+Dsa.factorial(5));
//
//        System.out.println("----"+"abc".substring(1));
//        System.out.println("----"+"abc".substring(0,1));
//        DynamicProgram.permute("abcd", "");
//        ArrayList<String> ll = DynamicProgram.getAllCombination("abcd", "", new ArrayList<String>());
//        ll.forEach(System.out::println);

        int[] sSumArr = Array.subArrayRequiredSum(new int[]{1,26,3,4,5,6,7,8}, 25);
        Arrays.stream(sSumArr).forEach(System.out::print);
        System.out.println();

        int[] twoSumArr = Array.sumOfTwoElement(new int[]{2,3,4,5}, 9);
        Arrays.stream(twoSumArr).forEach(System.out::print);
        System.out.println();

        int[] pArr = Array.prefixSum(new int[]{2,3,4});
        Arrays.stream(pArr).forEach(System.out::print);
        System.out.println();

        /*
        shift left
         */

        int[] sArr = Array.shiftLeft(new int[]{2,3,4,9,5,6}, 3);
        Arrays.stream(sArr).forEach(System.out::print);
        System.out.println();
        /*
        reverse an array
         */
        int[] rArr = Array.reverseArray(new int[]{2,3,4,9,5,6});
        Arrays.stream(rArr).forEach(System.out::print);
        System.out.println();
        IntStream.range(0, rArr.length)
                .map(i -> rArr[rArr.length -1 - i])
                        .forEach(System.out::print);
        //Stream
//        StreamApi.stream();

        /*
        sq rt
         */
        System.out.println("Sq.rt : "+Array.sqrt(64));

        /*
         Last occurrence in a sorted array
         */
        System.out.println("lastOccurrence:"+Array.lastOccurrence(new int[]{1,2,3,3,4,4,4,5,5,6,7,8,8,9}, 4));

        /*
         First occurrence in a sorted array
         */
        System.out.println("firstOccurrence:"+Array.firstOccurrence(new int[]{1,2,3,3,4,4,4,5,5,6,7,8,8,9}, 4));
        /*
        Binary search in a sorted array
         */

        System.out.println("Binary Search:"+Array.binarySearch(new int[]{1,2,3,4,5,6,7,8,9}, 8));

        /*
        Rain trapping water
         */

        System.out.println(Array.trappingRainWater(new int[]{3,0,2,0,4,0,4,5}));

        System.out.println("-------Stream EPAM------");
        StreamApi.streamCoding();

//        System.out.println(DynamicProgram.findSecondLargest(new int[]{2,5, 7,1,9,3,8,11}, 6));
//        DynamicProgram.cutRod(new int[]{2,5, 8,7}, 4);
//
//        System.out.println("Welcome to Microsoft DSA Practice section");
//
//        System.out.println(DynamicProgram.maxProduct(new int[]{2, 3, -4, -2,5}));
//        System.out.println(DynamicProgram.maxProduct(new int[]{2, 3, -4,5}));


//        String s1 = "AGGTAB";
//        String s2 = "GXTXAYB";
//        int m = s1.length();
//        int n = s2.length();
//        int[][] dp = new int[m + 1][n + 1];
//        for (int i = 0; i <= m; i++) {
//            for (int j = 0; j <= n; j++) {
//                dp[i][j] = -1; // Initialize dp array with -1
//            }
//        }
//
//        System.out.println("Length of LCS: " + DynamicProgram.lcsR(s1, s2, m, n, dp));
//        // lis
//        System.out.println(DynamicProgram.lis(new int[]{10,22,9,33,21,50,41,60,80})); // Output: 6
//        System.out.println(DynamicProgram.lis(new int[]{5, 8, 3, 7, 9, 1})); // Output: 6

        //


//        int[] nums = {-2, 1, -9, 4, -1, 2, 1, -5, 4};
//        int[] r = Array.maxValueSubArrayWithIndices(nums);
//        int[] r = Array.maximumValueSubArray(nums);
//        System.out.println("Max SubArray start: "+r[0]+", end index: "+r[1]+", sum: "+r[2]);
//        System.out.println(Array.maxValueSubArray(nums)); // Output: 6
//        Array.sortColors(new int[]{2,0,2,1,1,0}); // Output: [0,0,1,1,2,2]
//        Array.sortColors(new int[]{2,0,1,0}); // Output: [0,0,1,1,2,2]
//        Array.sortColors(new int[]{1,1,2,0}); //


//        List<List<Integer>> a = Array.getSequenceSubset("12365478652389"); // Output: 8
//        for(List<Integer> l:a){
//            for(Integer i:l){
//                System.out.print(i);
//            }
//            System.out.println();
//        }

        // two sum
//        int[]  op = Array.twoSum(new int[]{2,7,11,15},18);
//        int[]  op = Array.twoSum(new int[]{2,7,11,15},26);
//        int[]  op = Array.twoSum(new int[]{2,2},4);
//        int[]  op = Array.twoSum(new int[]{2},4);
//        System.out.println("index1: "+op[0]+", index2: "+op[1]);

//        System.out.println(Array.maxProfitDaySell(new int[]{7,1,5,3,6,4})); // Output: 5
//        System.out.println(Array.maxProfitDaySell(new int[]{7,6,5,4,3,2,1})); // Output: 5
//        System.out.println(Array.maxProfitDaySell(new int[]{7,7})); // Output: 5
//        System.out.println(Array.maxProfitDaySell(new int[]{7,8, 6, 2, 3, 4, 15, 7, 9})); // Output: 5

//        System.out.println(Array.minWindow("ADOBECODEBANC", "ABC")); // Output: "BANC"

        // Sliding Window
//        System.out.println(SlidingWindow.longestSubstring("abcabcbb")); // Output: 3

//        List<String> x = Util.generateBinaryNumbers(10);
//        for(String s:x){
//            System.out.print(s+", ");
//        }


//        int[] arr = {2,0,3,0,1};
//        int trappedWater = TrappingRainWater.trappedWater(arr);
//        System.out.println("trapped Water:"+trappedWater);
//
//        int[] arrBinary = { 1, 2, 3, 4, 5, 6, 7, 8};
//        int positionOfValue = FirstOccurance.binarySearch(arrBinary, 5);
//        System.out.println("position: "+String.valueOf(positionOfValue));
//
//        int[] arrBinaryF = { 1, 1, 2, 3, 4, 4, 5, 5, 6, 7, 8};
//        int positionOfValueF = FirstOccurance.findFistOccurance(arrBinaryF, 5);
//        System.out.println("first occourance: "+String.valueOf(positionOfValueF));
//
//        int[] arrBinaryL = { 1, 1, 2, 3, 4, 4, 5, 5, 5, 5, 6, 7, 8};
//        int positionOfValueL = FirstOccurance.findLastOccurance(arrBinaryL, 5);
//        System.out.println("Last occourance: "+String.valueOf(positionOfValueL));
//
//        int[] arrBinaryNoOfElement = { 1, 1, 2, 3, 4, 4, 5, 5, 5, 5, 6, 7, 8};
//        int element = 5;
//        int numberOfElement = FirstOccurance.findLastOccurance(arrBinaryNoOfElement, element) -
//                FirstOccurance.findFistOccurance(arrBinaryF, element) + 1;
//        System.out.println("numberOfElement: "+String.valueOf(numberOfElement));
//
////        long ans = SquareRoot.findSquareRootOfReal((long) 2);
////        System.out.println("squareroot of:5.4"+String.valueOf(ans));
//        int[] arraySum2Element = { -2, -5, 0, 7, 2, -9, -7};
//        TwoElementSum.printTwoElementWhoseSum(arraySum2Element, 9);
//
//        int [] prefixArray = TwoElementSum.getPrefixSum(arraySum2Element);
//        for(int i: prefixArray){
//            System.out.print(""+i+", ");
//        }
//        LinkedList linkedList = new LinkedList();
//        LinkedList.insert(linkedList,5);
//        LinkedList.insert(linkedList,4);
//        LinkedList.insert(linkedList,3);
//        LinkedList.insert(linkedList,2);
//        LinkedList.traverse(linkedList);
//
//        String[] votes = {"FVSHJIEMNGYPTQOURLWCZKAX","AITFQORCEHPVJMXGKSLNZWUY","OTERVXFZUMHNIYSCQAWGPKJL","VMSERIJYLZNWCPQTOKFUHAXG","VNHOZWKQCEFYPSGLAMXJIUTR","ANPHQIJMXCWOSKTYGULFVERZ","RFYUXJEWCKQOMGATHZVILNSP","SCPYUMQJTVEXKRNLIOWGHAFZ","VIKTSJCEYQGLOMPZWAHFXURN","SVJICLXKHQZTFWNPYRGMEUAO","JRCTHYKIGSXPOZLUQAVNEWFM","NGMSWJITREHFZVQCUKXYAPOL","WUXJOQKGNSYLHEZAFIPMRCVT","PKYQIOLXFCRGHZNAMJVUTWES","FERSGNMJVZXWAYLIKCPUQHTO","HPLRIUQMTSGYJVAXWNOCZEKF","JUVWPTEGCOFYSKXNRMHQALIZ","MWPIAZCNSLEYRTHFKQXUOVGJ","EZXLUNFVCMORSIWKTYHJAQPG","HRQNLTKJFIEGMCSXAZPYOVUW","LOHXVYGWRIJMCPSQENUAKTZF","XKUTWPRGHOAQFLVYMJSNEIZC","WTCRQMVKPHOSLGAXZUEFYNJI"};
//        System.out.println(RankTeam.byVotes(votes));
//
//        ListNode[] listNodes = {new ListNode(-2, new ListNode(-1,new ListNode(-1, new ListNode(-1, null)))),
//                null};
//        ListNode node = Heap.mergeKSortedListPQ(listNodes);
//        System.out.println("\n\n");
//        while (node != null){
//            System.out.print(" "+node.val);
//            node = node.next;
//        }
//
//        Node first = new Node(9);
//        first.next = new Node(4);
//
//        Node second = new Node(7);
//        second.next = new Node(3);
//
//        Node ans = LinkedList.addTwoNumberLinkedList(first,second);
//        LinkedList.traverseNode(ans);
//        int[] as = {5,6,1,2,3,7,4,4,9};
//        Array.findTwoElement(as, 8);

        InterviewReadyNess.rotateArray(new int[]{1,2,3,4,5,6,7,8,9}, 3);
        InterviewReadyNess.streamI();

        boolean s = Array.exist(new char[][]{{'a','b'},{'v','b'}}, "bv");
        System.out.println("exist "+s);

    }
}
