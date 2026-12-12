package src.monopoly;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {

        String fileName = "results.csv";
        Files.deleteIfExists(Path.of(fileName)); // start new file on every run to avoid old data

        simulate();
    }

    public static void simulate() throws IOException {
        Driver driverA = new Driver(JailStrategy.A);
        Driver driverB = new Driver(JailStrategy.B);

        for (int i = 0; i < 10; i++) {
            for (int j = 1000; j <= 1_000_000; j *= 10) {
                driverA.run(j);
                driverA.results();
                driverA.saveCsv("results.csv");

                driverB.run(j);
                driverB.results();
                driverB.saveCsv("results.csv");
            }
        }
    }

}
