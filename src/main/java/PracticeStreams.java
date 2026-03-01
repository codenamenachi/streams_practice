import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PracticeStreams {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum=numbers.stream().mapToInt(x->x).sum();
        System.out.println(sum);


        System.out.println(numbers.stream().filter(x->x%2==0).collect(Collectors.toList()));


        System.out.println(numbers.stream().max(Integer::compareTo));


        System.out.println(numbers.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList()));


        List<String> textx = Arrays.asList("hello", "world", "world");
        System.out.println(textx.stream().map(String::toUpperCase).collect(Collectors.toList()));

        System.out.println(textx.stream().distinct().collect(Collectors.toList()));


        System.out.println(textx.stream().collect(Collectors.groupingBy(a->a, Collectors.counting())));

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "IT", 95000),
                new Employee("Bob", "HR", 55000),
                new Employee("Charlie", "IT", 85000)
        );

        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDept)));

        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.maxBy(Comparator.comparing(Employee::getSal)))));
    }
}

class Employee{

    private String name;
    private String dept;
    private int sal;

    public Employee(String name, String dept, int sal) {
        this.name = name;
        this.dept = dept;
        this.sal = sal;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public int getSal() {
        return sal;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", dept='" + dept + '\'' +
                ", sal=" + sal +
                '}';
    }
}

