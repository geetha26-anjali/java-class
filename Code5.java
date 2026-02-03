class Employee {
    String name;
    double basicSalary;
    void calculateGrossSalary() {

        double hra = basicSalary * 0.20; 
        double da = basicSalary * 0.10; 

        double grossSalary = basicSalary + hra + da;
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA (20%): " + hra);
        System.out.println("DA (10%): " + da);
        System.out.println("Gross Salary: " + grossSalary);
    }
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Geetha";
        emp.basicSalary = 20000;
        emp.calculateGrossSalary();
    }
}
