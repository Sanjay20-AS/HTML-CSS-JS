import java.util.*;
import java.util.function.*;

@RequiredArgsConstructor
@Data

interface Calculator{
    int calculate(int a, int b);
}
class Employee{
    private int id;
    private String name;
    private double salary;


    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}

public class Main
{
	public static void main(String[] args){
        Calculator add= (a,b) -> a + b;
        Calculator mul= (a,b) -> a * b;

        int ansAdd= add.calculate(5, 3);
        int ansMul= mul.calculate(5, 3);
		System.out.println("Addition: " + ansAdd);
        System.out.println("Multiplication: " + ansMul);


        //predicate
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is 5 even? " + isEven.test(5));
        System.out.println("Is -3 even? " + isEven.test(-3));


        //function
        Function<String, Integer> length = s -> s.length();
        System.out.println("Length of 'Hello': " + length.apply("Hello"));


        //consumer
        Consumer<String> consumer = name -> System.out.println("Hello, " + name);
        consumer.accept("World!");
        

        //supplier
        Supplier<String> supplier= () -> "Hello, springBoot!";
        System.out.println(supplier.get());


        List<Employee> employees= Arrays.asList(
            new Employee(1, "Alice", 50000),
            new Employee(2, "Bob", 60000),
            new Employee(3, "Charlie", 55000)
        );

        employees.stream()
            .filter(emp -> emp.getSalary() >= 55000)
            .forEach(System.out::println);
        
	}
}
