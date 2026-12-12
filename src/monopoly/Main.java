package src.monopoly;

public class Main {
    public static void main(String[] args) {
        Driver driverA1 = new Driver(JailStrategy.A);
        Driver driverA10 = new Driver(JailStrategy.A);
        Driver driverA100 = new Driver(JailStrategy.A);
        Driver driverA1000 = new Driver(JailStrategy.A);

        Driver driverB1 = new Driver(JailStrategy.B);
        Driver driverB10 = new Driver(JailStrategy.B);
        Driver driverB100 = new Driver(JailStrategy.B);
        Driver driverB1000 = new Driver(JailStrategy.B);

        driverA1.run(1_000);
        driverA10.run(10_000);
        driverA100.run(100_000);
        driverA1000.run(1_000_000);

        driverB1.run(1_000);
        driverB10.run(10_000);
        driverB100.run(100_000);
        driverB1000.run(1_000_000);

        driverA1.results();
        driverA10.results();
        driverA100.results();
        driverA1000.results();

        driverB1.results();
        driverB10.results();
        driverB100.results();
        driverB1000.results();
    }
}
