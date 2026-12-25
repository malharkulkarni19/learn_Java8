package LearnJava8.EmployeeCompany;

public class Student {
    public static void main(String[] args) {
        Employee employee = () -> "Software Engineer";
        System.out.println(employee.getName());

        Employee editor = () -> "Lokmat";
        System.out.println(editor.getName());
    }
}
