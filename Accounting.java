
public class Accounting extends Employee implements Payable {

    public static final String SPECIAL_ID = "ACC-001";

    protected double baseSalaryStaff = 3000;
    protected double baseSalaryManager = 5000;

    @Override
    public String getEmployeeInfo() {
        return super.getEmployeeInfo() + ", SpecialID: " + SPECIAL_ID;
    }

    public String getAccountingInfo() {
        return "Accounting Info -> Role: " + role 
                + ", Staff Salary: " + baseSalaryStaff
                + ", Manager Salary: " + baseSalaryManager;
    }

    @Override
    public double calculateSalary(Employee e) {
        return coreSalary(e);
    }

    @Override
    public double calculateSalary(Employee e, double bonusFactor) {
        return coreSalary(e) * bonusFactor;
    }

    public double coreSalary(Employee e) {
        if (e.role == null) return 0;

        switch (e.role.toLowerCase()) {
            case "staff":
                return baseSalaryStaff;
            case "manager":
                return baseSalaryManager;
            default:
                return 0;
        }
    }
}
