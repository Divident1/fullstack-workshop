import java.util.*;
import java.util.stream.Collectors;

record Employee(
        Long id,
        String name,
        String department,
        double salary,
        int yearsOfService,
        List<String> skills) {
}

public class StreamExercise {

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1L, "Alice", "Engineering", 85000, 5, List.of("Java", "Python")),
                new Employee(2L, "Bob", "Engineering", 75000, 3, List.of("Java", "JavaScript")),
                new Employee(3L, "Charlie", "Sales", 65000, 7, List.of("Communication", "CRM")),
                new Employee(4L, "Diana", "Engineering", 95000, 8, List.of("Java", "Kotlin", "Go")),
                new Employee(5L, "Eve", "HR", 55000, 2, List.of("Recruiting", "Communication")),
                new Employee(6L, "Frank", "Sales", 70000, 4, List.of("Negotiation", "CRM")));

        System.out.println("1. Filter & Sort: Engineering employees sorted by salary (descending)");
        List<Employee> engineeringSorted = employees.stream()
                .filter(e -> "Engineering".equals(e.department()))
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .collect(Collectors.toList());
        engineeringSorted.forEach(e -> System.out.println(e.name()));

        System.out.println("\n2. Map & Collect: List of all employee names in uppercase");
        List<String> upperNames = employees.stream()
                .map(e -> e.name().toUpperCase())
                .collect(Collectors.toList());
        System.out.println(upperNames);

        System.out.println("\n3. Grouping: Group employees by department");
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::department));
        byDept.forEach((dept, list) -> System.out
                .println(dept + "=" + list.stream().map(Employee::name).collect(Collectors.toList())));

        System.out.println("\n4. Statistics:");
        double totalSalary = employees.stream()
                .mapToDouble(Employee::salary)
                .sum();
        System.out.println("Total Salary: $" + totalSalary);

        Map<String, Double> avgSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)));
        System.out.println("Avg by dept: " + avgSalaryByDept);

        Optional<Employee> highestPaid = employees.stream()
                .max(Comparator.comparingDouble(Employee::salary));
        highestPaid.ifPresent(e -> System.out.println("Highest paid: " + e.name()));

        System.out.println("\n5. FlatMap: All unique skills across all employees");
        List<String> uniqueSkills = employees.stream()
                .flatMap(e -> e.skills().stream())
                .distinct()
                .collect(Collectors.toList());
        System.out.println(uniqueSkills);

        System.out.println("\n6. Partitioning: Partition employees by salary > 70000");
        Map<Boolean, List<Employee>> partitioned = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.salary() > 70000));
        partitioned.forEach(
                (k, v) -> System.out.println(k + "=" + v.stream().map(Employee::name).collect(Collectors.toList())));

        System.out.println("\n7. Reduce: Calculate total years of service");
        int totalYears = employees.stream()
                .mapToInt(Employee::yearsOfService)
                .sum();
        System.out.println(totalYears + " years");

        System.out.println("\n8. Complex: Find departments where average salary > 70000");
        List<String> highPayingDepts = avgSalaryByDept.entrySet().stream()
                .filter(entry -> entry.getValue() > 70000)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println(highPayingDepts);
    }
}
