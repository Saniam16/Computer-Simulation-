import java.util.ArrayList;

public class TestSimulation {

    public static void main(String[] args) {

        SimulationEngine engine =
                new SimulationEngine();

        ArrayList<Customer> customers =
                engine.generateCustomers(
                        100,
                        1,
                        8,
                        1,
                        6);

        engine.runSimulation(customers);

        QueueStatistics stats =
                engine.calculateStatistics(
                        customers);

        System.out.println(
                "Average Waiting Time: "
                        + stats.getAverageWaitingTime());

        System.out.println(
                "Average Service Time: "
                        + stats.getAverageServiceTime());

        System.out.println(
                "Average Time In System: "
                        + stats.getAverageSystemTime());

        System.out.println(
                "Customers Who Waited: "
                        + stats.getCustomersWhoWaited());

        System.out.println(
                "Utilization: "
                        + stats.getServerUtilization()
                        + "%");
    }
}