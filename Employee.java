
public class Employee extends Person {
    protected String role;

    public String getRole() {
        return role;
    }

    public String getEmployeeInfo() {
        return getInfo() + ", Role: " + role;
    }
}
