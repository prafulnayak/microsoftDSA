import java.util.*;
import java.util.stream.Collectors;

public class InterviewReadyNess {

    //rotate an array
    static void rotateArray(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        rotateArrayFromTo(arr, 0, n-1);
        rotateArrayFromTo(arr, 0, k-1);
        rotateArrayFromTo(arr, k, n-1);
        Arrays.stream(arr).forEach(System.out::print);
    }

    private static void rotateArrayFromTo(int[] arr, int start, int end) {
        int temp;
        while(start < end) {
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    static void streamI(){
        List<Integer> list = List.of(1,2,3,4,5,6,7,8,9);
        Optional<Integer> sum = list.stream().filter(n -> n % 2  == 0).reduce(Integer::sum);
        System.out.println("sum: "+sum);

        List<String> sList = List.of("2","3","a","'","3");
        int summed = sList.stream().filter(s -> {
            try {
                Integer.parseInt(s);
                return true;
            }catch (NumberFormatException e) {
                return false;
            }
        }).mapToInt(Integer::parseInt).sum();
        System.out.println("summed "+summed);


        //list of employee with data
        List<Employee> employees = List.of(
                new Employee("Alice", 30, 70000, "HR"),
                new Employee("Bob", 25, 50000, "PAY"),
                new Employee("Charlie", 35, 80000, "HR")
        );

        //list of employee with data
        List<Employee> employees1 = List.of(
                new Employee("Alice7", 30, 70000, "HR"),
                new Employee("Bob", 25, 500000, "PAY"),
                new Employee("Charlie", 35, 80000, "HR")
        );

        Map<String, List<Employee>> dept =  employees.stream().collect(Collectors.groupingBy(e-> e.department));


        List<List<Employee>> lE = new ArrayList<>();
        lE.add(employees1);
        lE.add(employees);

        List<Employee> employees2 = lE.stream().flatMap(List::stream).distinct().collect(Collectors.toList());

        employees2.forEach(e -> System.out.println(e.getName()));
    }


}
