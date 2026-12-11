public class WordSearchTest {
    public static void main(String[] args) {
        // Test Case 1: Word exists horizontally
        char[][] board1 = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        System.out.println("Test 1 - Word 'ABCCED': " + Array.exist(board1, "ABCCED")); // Expected: true
        System.out.println("Test 2 - Word 'SEE': " + Array.exist(board1, "SEE"));       // Expected: true
        System.out.println("Test 3 - Word 'ABCB': " + Array.exist(board1, "ABCB"));     // Expected: false (can't reuse 'B')

        // Test Case 2: Simple grid
        char[][] board2 = {
            {'a', 'b'},
            {'c', 'd'}
        };
        System.out.println("Test 4 - Word 'abcd': " + Array.exist(board2, "abcd"));     // Expected: true
        System.out.println("Test 5 - Word 'acdb': " + Array.exist(board2, "acdb"));     // Expected: true
        System.out.println("Test 6 - Word 'abad': " + Array.exist(board2, "abad"));     // Expected: false (can't reuse 'a')

        // Test Case 3: Single cell
        char[][] board3 = {{'a'}};
        System.out.println("Test 7 - Word 'a': " + Array.exist(board3, "a"));           // Expected: true
        System.out.println("Test 8 - Word 'ab': " + Array.exist(board3, "ab"));         // Expected: false

        // Test Case 4: Word not in grid
        char[][] board4 = {
            {'a', 'b'},
            {'c', 'd'}
        };
        System.out.println("Test 9 - Word 'xyz': " + Array.exist(board4, "xyz"));       // Expected: false

        // Test Case 5: Complex path
        char[][] board5 = {
            {'C', 'A', 'A'},
            {'A', 'A', 'A'},
            {'B', 'C', 'D'}
        };
        System.out.println("Test 10 - Word 'AAB': " + Array.exist(board5, "AAB"));      // Expected: true
    }
}

