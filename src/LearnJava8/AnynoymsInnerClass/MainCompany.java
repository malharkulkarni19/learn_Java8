package LearnJava8.AnynoymsInnerClass;

public class MainCompany {
    public static void main(String[] args) {
        Employee employee = new SoftEngineer();
        System.out.println(employee.getSalary() + " is salary and designation is -> " + employee.getDesignation());
    }
}
