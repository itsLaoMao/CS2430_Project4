package src.monopoly;

public class Main {
    public static void main(String[] args) {
        Driver driverA = new Driver(JailStrategy.A);
        Driver driverB = new Driver(JailStrategy.B);

        driverA.run(100000);
        driverB.run(100000);

        driverA.results();
        driverB.results();
    }
}
