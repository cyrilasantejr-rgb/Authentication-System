package Project2;

public class SalariedWorker extends Employee {
    private float yearlySalary;

    public SalariedWorker(String firstName, String lastName, float yearlySalary) {
        super(firstName, lastName);
        this.yearlySalary = yearlySalary;
    }

    @Override
    public float GetPaycheck() {
        return yearlySalary / 12; // Monthly paycheck
    }

    @Override
    public String toString() {
        return super.toString() + ", Salary: " + yearlySalary;
    }
}