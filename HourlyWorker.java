package Project2;

public class HourlyWorker extends Employee {
    private float hourlyRate; // Hourly rate
    private int hoursWorked;

    public HourlyWorker(String firstName, String lastName, float hourlyRate, int hoursWorked) {
        super(firstName, lastName);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public float GetPaycheck() {
        return hourlyRate * hoursWorked; // Total pay
    }

    @Override
    public String toString() {
        // Format the output to align with the rest of the classes
        return "Id:" + getEmployeeNumber() + " - " + getLastName() + ", " + getFirstName() + ", Hourly Rate: " + hourlyRate + ", Hours Worked: " + hoursWorked;
    }
}