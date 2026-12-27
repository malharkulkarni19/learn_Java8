package LearnJava8.AnynoymsInnerClass;

public class MainCompany {
    public static void main(String[] args) {
        Employee employee = new Employee() {
            @Override
            public String getSalary() {
                return "10";
            }

            @Override
            public String getDesignation() {
                return "Software Engineer";
            }
        };
        System.out.println(employee.getSalary() + " is salary and designation is -> " + employee.getDesignation());
    }
}
