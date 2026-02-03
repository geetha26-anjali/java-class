class Employee {

    private double salary;
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary! Salary cannot be negative.");
        }
    }
    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.setSalary(25000);  
        System.out.println("Salary: " + emp.getSalary());

        emp.setSalary(-5000);  
        System.out.println("Salary after invalid input: " + emp.getSalary());
    }
}


