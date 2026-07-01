public class QueueStatistics {

    private double averageWaitingTime;
    private double averageServiceTime;
    private double averageSystemTime;
    private double maximumWaitingTime;
    private double serverUtilization;
    private double averageQueueLength;

    private int customersWhoWaited;

    public double getAverageWaitingTime() {
        return averageWaitingTime;
    }

    public void setAverageWaitingTime(double averageWaitingTime) {
        this.averageWaitingTime = averageWaitingTime;
    }

    public double getAverageServiceTime() {
        return averageServiceTime;
    }

    public void setAverageServiceTime(double averageServiceTime) {
        this.averageServiceTime = averageServiceTime;
    }

    public double getAverageSystemTime() {
        return averageSystemTime;
    }

    public void setAverageSystemTime(double averageSystemTime) {
        this.averageSystemTime = averageSystemTime;
    }

    public double getMaximumWaitingTime() {
        return maximumWaitingTime;
    }

    public void setMaximumWaitingTime(double maximumWaitingTime) {
        this.maximumWaitingTime = maximumWaitingTime;
    }

    public double getServerUtilization() {
        return serverUtilization;
    }

    public void setServerUtilization(double serverUtilization) {
        this.serverUtilization = serverUtilization;
    }

    public double getAverageQueueLength() {
        return averageQueueLength;
    }

    public void setAverageQueueLength(double averageQueueLength) {
        this.averageQueueLength = averageQueueLength;
    }

    public int getCustomersWhoWaited() {
        return customersWhoWaited;
    }

    public void setCustomersWhoWaited(int customersWhoWaited) {
        this.customersWhoWaited = customersWhoWaited;
    }
}