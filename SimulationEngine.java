import java.util.ArrayList;
import java.util.Random;

public class SimulationEngine {

    private Random random = new Random();

    public ArrayList<Customer> generateCustomers(
            int numberOfCustomers,
            double interArrivalMin,
            double interArrivalMax,
            double serviceMin,
            double serviceMax) {

        ArrayList<Customer> customers = new ArrayList<>();

        double currentArrival = 0;

        for (int i = 1; i <= numberOfCustomers; i++) {

            double interArrival =
                    uniform(interArrivalMin,
                            interArrivalMax);

            currentArrival += interArrival;

            double serviceTime =
                    uniform(serviceMin,
                            serviceMax);

            Customer customer =
                    new Customer(
                            i,
                            interArrival,
                            currentArrival,
                            serviceTime);

            customers.add(customer);
        }

        return customers;
    }

    public void runSimulation(ArrayList<Customer> customers) {

        for (int i = 0; i < customers.size(); i++) {

            Customer current = customers.get(i);

            if (i == 0) {

                current.setServiceStartTime(
                        current.getArrivalTime());

            } else {

                Customer previous =
                        customers.get(i - 1);

                current.setServiceStartTime(
                        Math.max(
                                current.getArrivalTime(),
                                previous.getServiceEndTime()
                        ));
            }

            current.setWaitingTime(
                    current.getServiceStartTime()
                            - current.getArrivalTime());

            current.setServiceEndTime(
                    current.getServiceStartTime()
                            + current.getServiceTime());

            current.setTimeInSystem(
                    current.getWaitingTime()
                            + current.getServiceTime());
        }
    }

    public QueueStatistics calculateStatistics(
            ArrayList<Customer> customers) {

        QueueStatistics stats =
                new QueueStatistics();

        double totalWaiting = 0;
        double totalService = 0;
        double totalSystem = 0;

        double maximumWaiting = 0;

        int customersWhoWaited = 0;

        for (Customer customer : customers) {

            totalWaiting += customer.getWaitingTime();

            totalService += customer.getServiceTime();

            totalSystem += customer.getTimeInSystem();

            if (customer.getWaitingTime() > 0) {
                customersWhoWaited++;
            }

            if (customer.getWaitingTime() >
                    maximumWaiting) {

                maximumWaiting =
                        customer.getWaitingTime();
            }
        }

        int n = customers.size();

        double simulationTime =
                customers.get(n - 1)
                        .getServiceEndTime();

        stats.setAverageWaitingTime(
                totalWaiting / n);

        stats.setAverageServiceTime(
                totalService / n);

        stats.setAverageSystemTime(
                totalSystem / n);

        stats.setMaximumWaitingTime(
                maximumWaiting);

        stats.setCustomersWhoWaited(
                customersWhoWaited);

        stats.setServerUtilization(
                (totalService / simulationTime)
                        * 100);

        stats.setAverageQueueLength(
                totalWaiting /
                        simulationTime);

        return stats;
    }

    private double uniform(double min,
                           double max) {

        return min +
                (max - min)
                        * random.nextDouble();
    }
}