import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    String dept;
    int salary;
    List<String> skills;

    Employee(int id, String name, String dept, int salary, List<String> skills) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.skills = skills;
    }

    @Override
    public String toString() {
        return name + " | " + dept + " | " + salary;
    }
}

public class Assignment4 {
    public static void main(String[] args) {

        List<Employee> employees = List.of(
            new Employee(1, "Aman", "IT", 70000, List.of("Java", "Spring")),
            new Employee(2, "Ravi", "HR", 40000, List.of("Recruitment")),
            new Employee(3, "Neha", "IT", 90000, List.of("Java", "Docker")),
            new Employee(4, "Pooja", "Finance", 60000, List.of("Excel", "Accounts")),
            new Employee(5, "Aman", "IT", 70000, List.of("Java", "Spring"))
        );

        //TASK 1
        List<Employee> t1 = employees.stream()
                .filter(e -> e.salary > 60000)
                .toList();
        System.out.println("Task 1: " + t1);

        //TASK 2
        List<String> t2 = employees.stream()
                .map(e -> e.name)
                .toList();
        System.out.println("Task 2: " + t2);

        //TASK 3
        List<String> t3 = employees.stream()
                .map(e -> e.name)
                .distinct()
                .toList();
        System.out.println("Task 3: " + t3);

        //TASK 4
        List<Employee> t4 = employees.stream()
                .sorted(Comparator.comparingInt(e -> -e.salary))
                .toList();
        System.out.println("Task 4: " + t4);

        //TASK 5
        List<Employee> t5 = employees.stream()
                .sorted(Comparator.comparingInt(e -> -e.salary))
                .skip(1)
                .limit(2)
                .toList();
        System.out.println("Task 5: " + t5);

        //TASK 6
        Set<String> t6 = employees.stream()
                .flatMap(e -> e.skills.stream())
                .collect(Collectors.toSet());
        System.out.println("Task 6: " + t6);

        //TASK 7
        int t7 = employees.stream()
                .map(e -> e.salary)
                .reduce(0, Integer::sum);
        System.out.println("Task 7: " + t7);

        //TASK 8
        int sum = employees.stream()
                .map(e -> e.salary)
                .reduce(0, Integer::sum);

        long count = employees.stream().count();
        double t8 = (double) sum / count;
        System.out.println("Task 8: " + t8);

        //TASK 9
        Map<String, List<Employee>> t9 = employees.stream()
                .collect(Collectors.groupingBy(e -> e.dept));
        System.out.println("Task 9: " + t9);

        //TASK 10
        Map<String, Employee> t10 = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(e -> e.salary)),
                                Optional::get
                        )
                ));
        System.out.println("Task 10: " + t10);

        //TASK 11
        List<String> t11 = employees.stream()
                .filter(e -> e.dept.equals("IT"))
                .filter(e -> e.salary > 60000)
                .flatMap(e -> e.skills.stream())
                .distinct()
                .sorted()
                .limit(3)
                .toList();
        System.out.println("Task 11: " + t11);

        //TASK 12
        Map<String, Map<String, Double>> t12 = employees.stream()
                .collect(Collectors.groupingBy(
                        e -> e.dept,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    double total = list.stream()
                                            .map(e -> e.salary)
                                            .reduce(0, Integer::sum);

                                    double average = total / list.size();
                                    double empCount = list.size();

                                    Map<String, Double> report = new HashMap<>();
                                    report.put("total", total);
                                    report.put("average", average);
                                    report.put("count", empCount);

                                    return report;
                                }
                        )
                ));

        System.out.println("Task 12: " + t12);
    }
}
