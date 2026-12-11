import java.util.*;

public class Util {

    public static void utilTest(){
        Map<Character, Character> pairs = Map.of(
                '(', ')',
                '{', '}',
                '[', ']'
        );

    }
    public static List<String> generateBinaryNumbers(int n) {
        List<String> result = new ArrayList<>();
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("1");

        for (int i = 0; i < n; i++) {
            String current = queue.poll();
            result.add(current);
            queue.offer(current + "0");
            queue.offer(current + "1");
            System.out.println("Current queue: " + queue);
        }
        return result;
    }
}
