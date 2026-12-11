import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

public class StreamApi {

    static void streamCoding() {
         /*
        How do you find the second highest salary from a List of Employee objects using Streams?
     */
        List<Integer> list = List.of(2,5,1, 6,9,2,5,3,4);
        Optional<Integer> secondHighest = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        secondHighest.ifPresent(System.out::println);
        /*
        How would you convert a List<String> to a Map<String, Integer>
        where the key is the string and the value is its length?
         */
        List<String> str = List.of("hello", "abc", "bus");
//         = new HashMap<>();
        Map<String, Integer> mapStL = str.stream().collect(Collectors.toMap(s-> s, s -> s.length()));
        mapStL.forEach((k,value) ->{
            System.out.print(k);
            System.out.print(" - ");
            System.out.print(value);
            System.out.println();
        });

        String stringSeparatedByComma = str.stream().map(s -> s.toString()).collect(Collectors.joining(", "));
        System.out.println("stringSeparatedByComma - "+stringSeparatedByComma);

        //list of employee with data
        List<Employee> employees = List.of(
                new Employee("Alice", 30, 70000, "HR"),
                new Employee("Bob", 25, 50000, "PAY"),
                new Employee("Charlie", 35, 80000, "HR")
        );

        employees.stream().collect(Collectors.summingInt(Employee::getSalary));

        //Given a List<Integer>, return the sum of all even numbers.
        List<Integer> evenNumbers = list.stream().filter(n -> n % 2 == 0).collect(toList());
        int sum = list.stream().filter(n -> n % 2 == 0).mapToInt(Integer:: intValue).sum();
        System.out.println("sum of even number: "+sum);
        int sR = list.stream().filter(n -> n % 2 == 0).reduce(0, (a, b) -> a + b);
        System.out.println("sun using reduce "+sR);

        int minN = list.stream().reduce(Integer.MAX_VALUE, (a, b) -> a > b ? b : a );
        System.out.println("min "+minN);

        int[] arr = new int[]{3, 1, 4, 5, 7, 8, 9, 10};
        int min = Arrays.stream(arr).min().orElse(0);
        int max = Arrays.stream(arr).max().orElse(0);
        int missing = IntStream.rangeClosed(min, max)
                .filter(n -> IntStream.of(arr).noneMatch(no -> n == no))
                .findAny()
                .orElse(-1);
        System.out.println("missing: "+missing);

        int[]  as = IntStream.rangeClosed(min, max)
                .filter(n -> IntStream.of(arr).noneMatch(no -> n == no)).toArray();
        System.out.println("missing numbers");
        String res = IntStream.of(as).mapToObj(String::valueOf).reduce((a, b) -> a + " "+b).orElse("");
        System.out.println(res);

        //How can you group a List<Employee> by department?
        Map<String, List<Employee>> emp = employees.stream().collect(groupingBy(Employee::getDepartment));
        emp.forEach((d, l)->{
            System.out.println(d);
            l.forEach(empl-> System.out.println(empl.getName()));
        });

        //How do you count the frequency of each character in a String using streams?
        String nStr = "abcabcabcdfba";
        Map<Character, Long> freq = nStr.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(freq);
        //How would you merge two lists using streams and remove duplicates?
        List<String> str2 = List.of("hello", "abc", "busy");
        List<String> str3 = Stream.concat(str2.stream(),str.stream()).distinct().collect(toList());
        str3.forEach(System.out::println);
        //How to find the first non-repeated character in a String?
        Character result = nStr.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println("non-repeated character "+result);
    }


    static Optional<String> getUsername(){
        Optional<String> opt = Optional.empty();
        if(!opt.isEmpty()){
            return Optional.empty();
        }else{
            return Optional.of("jhgjh");
        }
    }
    static void stream(){
        System.out.println("--------------------------------------------------------------");
        int[] l = new int[]{2,3,4,5,6,7,8, 1};
        int suma = Arrays.stream(l).filter(num -> num %2 ==0).reduce(0, (a,b) -> a + b);
        System.out.println(" sum"+ suma);
        int minim = Arrays.stream(l).reduce(Integer.MAX_VALUE, (a,b) -> a > b ? b : a);
        System.out.println(" minimum : "+minim);

        Optional<String> oo = getUsername();
        oo.ifPresent(System.out::println);

        Optional<String> opt1 = Optional.of("Hello");       // must not be null
        Optional<String> opt2 = Optional.ofNullable(null);  // safe for null
        Optional<String> opt3 = Optional.empty();           // explicitly empty
        opt1.get();
        opt2 = Optional.of("dfsdf");
        opt2.get();

        String name = "Radsf";

        Optional<String> opName = Optional.ofNullable(name);

        String ax = opName.orElse("Ram");
        System.out.println("optional name "+ax);

        int[] arr = new int[]{9,1,2,4,5,6,7,8};
        int missingNumber = IntStream.rangeClosed(1, arr.length +1)
                .filter(num -> IntStream.of(arr).noneMatch(n -> n==num))
                .findAny()
                .orElse(-1);
        System.out.println("missing number : "+missingNumber);
        //even number
        IntStream.rangeClosed(1, 10)
                .filter(n -> n%2 ==0)
                .forEach(System.out::println);

        int fact = IntStream.rangeClosed(1, 5)
                .reduce(1, (a, b) -> a * b);
        System.out.println("fact : "+fact);

        List<Integer> numbersz = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        int summ = numbersz.parallelStream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("Parallel Sum: " + summ);

        System.out.println("-----collector----");
        List<String> namesz = Arrays.asList("Praful", "Ravi", "Anita", "Raj", "Ravi");
        Map<Integer, List<String>> map = namesz.stream()
                        .collect(groupingBy(String::length));
        System.out.println("---grouped: "+map);

        Map<Boolean, List<String>> partition = namesz.stream().collect(partitioningBy(n -> n.length() >4));

        System.out.println("partition : "+partition);

        System.out.println("-------terminal operator------");
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
        long count = numbers.stream().count();
        System.out.println("count "+count);
        int sum  = numbers.stream().reduce(0, Integer::sum);
        System.out.println(" sum: "+sum);
        boolean allAbove = numbers.stream().allMatch(n -> n > 5);
        System.out.println("All above 5: "+allAbove);
        Optional<Integer> min = numbers.stream().min(Integer::compare);
        System.out.println("min: "+min);
        List<String> words = Arrays.asList("Hello", "World", "Java");
        String res = words.stream().reduce("", (a, b) -> a + b);
        System.out.println("concat : "+res);

        System.out.println("-----intermediate operation----");
        List<String> names = Arrays.asList("Praful", "Ravi", "Anita", "Raj", "Ravi");
        names.stream().filter(n -> n.length() > 3)
                        .distinct()
                                .map(String::toUpperCase)
                                        .sorted()
//                                                .peek(System.out::println)
                                                        .limit(3).collect(Collectors.toList())

                                                                .forEach(System.out::println);

        System.out.println();
        System.out.println("-----Creation of stream------");
        Stream<String> stream1 = Stream.of("Prafulla", "Ravi", "Ram","Nayak");
        stream1.forEach(System.out::println);

//        int[] arra = new int[]{10, 20, 10, 30, 40,20, 50};
//
//        Set<Integer> duplicates = Arrays.stream(arra)
//                .collect(Collectors.groupingBy(e -> e, Collectors.counting())) // count occurrences
//                .entrySet()
//                .stream()
//                .filter(e -> e.getValue() > 1) // keep only those with count > 1
//                .map(Map.Entry::getKey)
//                .collect(Collectors.toSet());



    }
}
