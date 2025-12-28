package Project2;


import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class employeetest {

    @Before
    public void setUp() {
        // Reset the static employee number counter before each test
        Employee.resetEmployeeNumberCounter();
    }

    @Test
    public void testSalariedWorkerGetPaycheck() {
        // Create a SalariedWorker with an annual salary of 60000
        SalariedWorker sw = new SalariedWorker("Shashank", "Arora", 60000);
        
        // Expected monthly paycheck
        float expectedPaycheck = 60000 / 12;
        
        // Assert that the paycheck calculation is correct
        assertEquals(expectedPaycheck, sw.GetPaycheck(), 0.001);
    }

    @Test
    public void testSalariedWorkerToString() {
        // Create a SalariedWorker
        SalariedWorker sw = new SalariedWorker("Shashank", "Arora", 60000);
        
        // Expected string representation
        String expectedString = "Id:1 - Arora, Shashank, Salary: 60000.0";
        
        // Assert that the toString method returns the expected format
        assertEquals(expectedString, sw.toString());
    }

    @Test
    public void testHourlyWorkerGetPaycheck() {
        // Create an HourlyWorker with an HR of 20 and 160 hours worked
        HourlyWorker hw = new HourlyWorker("John", "Doe", 20, 160);
        
        // Expected paycheck based on hours worked and hourly rate
        float expectedPaycheck = 20 * 160;
        
        // Assert that the paycheck calculation is correct
        assertEquals(expectedPaycheck, hw.GetPaycheck(), 0.001);
    }

    @Test
    public void testHourlyWorkerToString() {
        // Create an HourlyWorker
        HourlyWorker hw = new HourlyWorker("John", "Doe", 20, 160);
        
        // Expected string representation
        String expectedString = "Id:1 - Doe, John, HR: 20.0, Hours Worked: 160";
        
        // Assert that the toString method returns the expected format
        assertEquals(expectedString, hw.toString());
    }
}
