package src.monopoly;

public class Main {
    public static void main(String[] args) {
        Driver driverA = new Driver(JailStrategy.A);
        Driver driverB = new Driver(JailStrategy.B);

        driverA.run(1000);
        driverA.results();

        driverA.run(10_000);
        driverA.results();

        driverA.run(100_000);
        driverA.results();

        driverA.run(1_000_000);
        driverA.results();

        driverB.run(1000);
        driverB.results();

        driverB.run(10_000);
        driverB.results();

        driverB.run(100_000);
        driverB.results();

        driverB.run(1_000_000);
        driverB.results();
    }
}
