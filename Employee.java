class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    void promote(double increment) {
        salary += increment;
    }

    public static void main(String[] args) {
        Employee e = new Employee("Ram", 30000);

        e.display();
        e.promote(5000);

        System.out.println("After Promotion:");
        e.display();
    }
}