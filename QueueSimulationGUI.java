import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class QueueSimulationGUI extends JFrame {

    private JTable inputTable;
    private JTable simulationTable;
    private JTable statisticsTable;

    private SimulationEngine engine;
    private ArrayList<Customer> customers;

    public QueueSimulationGUI() {

        engine = new SimulationEngine();
        customers = new ArrayList<>();

        setTitle("Bank Queue Simulation System");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // ==========================
        // CONTROL PANEL
        // ==========================

        JPanel controlPanel = new JPanel();

        JTextField txtCustomers = new JTextField("100", 5);
        JTextField txtInterMin = new JTextField("1", 5);
        JTextField txtInterMax = new JTextField("8", 5);
        JTextField txtServiceMin = new JTextField("1", 5);
        JTextField txtServiceMax = new JTextField("6", 5);

        JButton btnGenerate = new JButton("Generate Data");
        JButton btnSimulate = new JButton("Run Simulation");

        controlPanel.add(new JLabel("Customers"));
        controlPanel.add(txtCustomers);

        controlPanel.add(new JLabel("Interarrival Min"));
        controlPanel.add(txtInterMin);

        controlPanel.add(new JLabel("Interarrival Max"));
        controlPanel.add(txtInterMax);

        controlPanel.add(new JLabel("Service Min"));
        controlPanel.add(txtServiceMin);

        controlPanel.add(new JLabel("Service Max"));
        controlPanel.add(txtServiceMax);

        controlPanel.add(btnGenerate);
        controlPanel.add(btnSimulate);

        add(controlPanel, BorderLayout.NORTH);

        // ==========================
        // TABLES
        // ==========================

        inputTable = new JTable();
        simulationTable = new JTable();
        statisticsTable = new JTable();

        JTabbedPane tabs = new JTabbedPane();

        tabs.add("Input Data", new JScrollPane(inputTable));
        tabs.add("Simulation", new JScrollPane(simulationTable));
        tabs.add("Statistics", new JScrollPane(statisticsTable));

        add(tabs, BorderLayout.CENTER);

        // ==========================
        // GENERATE DATA
        // ==========================

        btnGenerate.addActionListener(e -> {

            try {

                int numberOfCustomers =
                        Integer.parseInt(txtCustomers.getText());

                double interMin =
                        Double.parseDouble(txtInterMin.getText());

                double interMax =
                        Double.parseDouble(txtInterMax.getText());

                double serviceMin =
                        Double.parseDouble(txtServiceMin.getText());

                double serviceMax =
                        Double.parseDouble(txtServiceMax.getText());

                customers =
                        engine.generateCustomers(
                                numberOfCustomers,
                                interMin,
                                interMax,
                                serviceMin,
                                serviceMax);

                loadInputTable();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid input values!");
            }
        });

        // ==========================
        // RUN SIMULATION
        // ==========================

        btnSimulate.addActionListener(e -> {

            if (customers.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Generate data first!");

                return;
            }

            engine.runSimulation(customers);

            QueueStatistics stats =
                    engine.calculateStatistics(customers);

            loadSimulationTable();

            loadStatisticsTable(stats);
        });

        setVisible(true);
    }

    // ==========================
    // INPUT TABLE
    // ==========================

    private void loadInputTable() {

        String[] columns = {
                "Customer ID",
                "Interarrival Time",
                "Arrival Time",
                "Service Time"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        for (Customer customer : customers) {

            model.addRow(new Object[]{

                    customer.getCustomerId(),

                    String.format("%.2f",
                            customer.getInterArrivalTime()),

                    String.format("%.2f",
                            customer.getArrivalTime()),

                    String.format("%.2f",
                            customer.getServiceTime())
            });
        }

        inputTable.setModel(model);
    }

    // ==========================
    // SIMULATION TABLE
    // ==========================

    private void loadSimulationTable() {

        String[] columns = {
                "Customer ID",
                "Arrival Time",
                "Service Time",
                "Service Start",
                "Waiting Time",
                "Service End",
                "Time In System"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        for (Customer customer : customers) {

            model.addRow(new Object[]{

                    customer.getCustomerId(),

                    String.format("%.2f",
                            customer.getArrivalTime()),

                    String.format("%.2f",
                            customer.getServiceTime()),

                    String.format("%.2f",
                            customer.getServiceStartTime()),

                    String.format("%.2f",
                            customer.getWaitingTime()),

                    String.format("%.2f",
                            customer.getServiceEndTime()),

                    String.format("%.2f",
                            customer.getTimeInSystem())
            });
        }

        simulationTable.setModel(model);
    }

    // ==========================
    // STATISTICS TABLE
    // ==========================

    private void loadStatisticsTable(
            QueueStatistics stats) {

        String[] columns = {
                "Statistic",
                "Value"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        model.addRow(new Object[]{
                "Customers Simulated",
                customers.size()
        });

        model.addRow(new Object[]{
                "Average Waiting Time",
                String.format("%.2f",
                        stats.getAverageWaitingTime())
        });

        model.addRow(new Object[]{
                "Average Service Time",
                String.format("%.2f",
                        stats.getAverageServiceTime())
        });

        model.addRow(new Object[]{
                "Average Time In System",
                String.format("%.2f",
                        stats.getAverageSystemTime())
        });

        model.addRow(new Object[]{
                "Maximum Waiting Time",
                String.format("%.2f",
                        stats.getMaximumWaitingTime())
        });

        model.addRow(new Object[]{
                "Customers Who Waited",
                stats.getCustomersWhoWaited()
        });

        model.addRow(new Object[]{
                "Server Utilization (%)",
                String.format("%.2f",
                        stats.getServerUtilization())
        });

        model.addRow(new Object[]{
                "Average Queue Length",
                String.format("%.2f",
                        stats.getAverageQueueLength())
        });

        statisticsTable.setModel(model);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new QueueSimulationGUI());
    }
}