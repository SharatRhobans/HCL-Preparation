class Employee {
    
    void salary() {
        System.out.println("Salary calculation");
    }
}

class PermanentEmployee extends Employee {
    
    void salary() {
        int basic = 30000;
        int bonus = 5000;
        int total = basic + bonus;
        
        System.out.println("Permanent Employee Salary: " + total);
    }
}

class ContractEmployee extends Employee {
    
    void salary() {
        int hours = 40;
        int rate = 500;
        int total = hours * rate;
        
        System.out.println("Contract Employee Salary: " + total);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        
        PermanentEmployee p = new PermanentEmployee();
        ContractEmployee c = new ContractEmployee();
        
        p.salary();
        c.salary();
    }
}