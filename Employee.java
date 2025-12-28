package Project2;

public abstract class Employee {
    private static int nextEmployeeNumber = 1;
    private int employeeNumber;
    private String firstName;
    private String lastName;

    public Employee(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.employeeNumber = nextEmployeeNumber++;
    }

    public static void resetEmployeeNumberCounter() {
        nextEmployeeNumber = 1;
    }

    public int getEmployeeNumber() {
        return employeeNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "Id:" + employeeNumber + " - " + lastName + ", " + firstName;
    }

    public abstract float GetPaycheck();
}