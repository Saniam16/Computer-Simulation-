public class Customer {

    private int customerId;

    private double interArrivalTime;
    private double arrivalTime;
    private double serviceTime;

    private double serviceStartTime;
    private double waitingTime;
    private double serviceEndTime;
    private double timeInSystem;

    public Customer(int customerId,
                    double interArrivalTime,
                    double arrivalTime,
                    double serviceTime) {

        this.customerId = customerId;
        this.interArrivalTime = interArrivalTime;
        this.arrivalTime = arrivalTime;
        this.serviceTime = serviceTime;
    }

    public int getCustomerId() {
        return customerId;
    }

    public double getInterArrivalTime() {
        return interArrivalTime;
    }

    public double getArrivalTime() {
        return arrivalTime;
    }

    public double getServiceTime() {
        return serviceTime;
    }

    public double getServiceStartTime() {
        return serviceStartTime;
    }

    public void setServiceStartTime(double serviceStartTime) {
        this.serviceStartTime = serviceStartTime;
    }

    public double getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(double waitingTime) {
        this.waitingTime = waitingTime;
    }

    public double getServiceEndTime() {
        return serviceEndTime;
    }

    public void setServiceEndTime(double serviceEndTime) {
        this.serviceEndTime = serviceEndTime;
    }

    public double getTimeInSystem() {
        return timeInSystem;
    }

    public void setTimeInSystem(double timeInSystem) {
        this.timeInSystem = timeInSystem;
    }
}