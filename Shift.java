public class Shift {
    private User employee;
    private String startTime;
    private String endTime;

    public Shift(User employee, String startTime, String endTime) {
        this.employee = employee;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public User getEmployee() { return employee; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }

    @Override
    public String toString() {
        return "Shift for " + employee.getUsername() + " from " + startTime + " to " + endTime;
    }
}
