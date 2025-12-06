import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountingTest {

    @Test
    public void testSalaryStaff() {
        Employee e = new Employee();
        e.setRole("staff");

        Accounting acc = new Accounting();
        double result = acc.calculateSalary(e);

        assertEquals(3000, result, 0.001);
    }

    @Test
    public void testSalaryManager() {
        Employee e = new Employee();
        e.setRole("manager");

        Accounting acc = new Accounting();
        double result = acc.calculateSalary(e);

        assertEquals(5000, result, 0.001);
    }

    @Test
    public void testSalaryWithBonus() {
        Employee e = new Employee();
        e.setRole("staff");

        Accounting acc = new Accounting();
        double result = acc.calculateSalary(e, 1.1);

        assertEquals(3300, result, 0.001);
    }
}
