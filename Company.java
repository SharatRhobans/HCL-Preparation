class Company {

    static final String companyName = "Tech Solutions";

    static int employeeCount = 0;

    Company() {
        employeeCount++;   
    }

    void display() {
        System.out.println("Company Name: " + companyName);
        System.out.println("Employee Count: " + employeeCount);
    }

    public static void main(String[] args) {

        Company emp1 = new Company();
        Company emp2 = new Company();
        Company emp3 = new Company();

        emp1.display();
    }
}
