package fr.saikoda.projectsimulator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    private static final int DEFAULT_NUMBER_OF_TASKS = 1000;
    private static final int DEFAULT_NUMBER_OF_RUNS = 1;
    private static final String DEFAULT_INPUT_FILE = "/values.csv";
    private static final double BASE_TASK_DURATION = 1.0; // Base duration for each task (arbitrary unit)

    public static void main(String[] args) {
        int numberOfTasks = parseIntArgument(args, 0, DEFAULT_NUMBER_OF_TASKS, "number of tasks");
        int numberOfRuns = parseIntArgument(args, 1, DEFAULT_NUMBER_OF_RUNS, "number of runs");
        String inputFile = parseStringArgument(args, 2, DEFAULT_INPUT_FILE);

        CsvValuesParser parser = new CsvValuesParser(inputFile);
        List<ProbabilityEntry> distribution = parser.parse();

        if (distribution.isEmpty()) {
            System.err.println("Failed to load probability distribution from " + inputFile);
            return;
        }

        System.out.println("Project Simulator");
        System.out.println("=================");
        System.out.println("Input file: " + inputFile);
        System.out.println("Number of tasks: " + numberOfTasks);
        System.out.println("Number of simulation runs: " + numberOfRuns);
        System.out.println("Base task duration: " + BASE_TASK_DURATION + " unit(s)");
        double expectedProjectDuration = numberOfTasks * BASE_TASK_DURATION;
        System.out.println("Expected project duration (if all tasks at 100%): " + expectedProjectDuration + " units");
        System.out.println();

        List<Double> results = runSimulations(distribution, numberOfTasks, numberOfRuns);

        displayResults(results, numberOfTasks, expectedProjectDuration, numberOfRuns);
    }

    private static List<Double> runSimulations(List<ProbabilityEntry> distribution, int numberOfTasks, int numberOfRuns) {
        List<Double> results = new ArrayList<>(numberOfRuns);

        for (int i = 0; i < numberOfRuns; i++) {
            ProjectSimulator simulator = new ProjectSimulator(distribution, numberOfTasks, BASE_TASK_DURATION);
            results.add(simulator.simulate());
        }

        return results;
    }

    private static void displayResults(List<Double> results, int numberOfTasks, double expectedProjectDuration, int numberOfRuns) {
        System.out.println("Simulation Results");
        System.out.println("------------------");

        if (numberOfRuns == 1) {
            double totalTime = results.getFirst();
            System.out.printf("Total project duration: %.2f units%n", totalTime);
            System.out.printf("Average task duration: %.2f units (%.1f%% of estimate)%n",
                    totalTime / numberOfTasks,
                    (totalTime / expectedProjectDuration) * 100);
        } else {
            double average = calculateAverage(results);
            double median = calculateMedian(results);
            double stdDev = calculateStandardDeviation(results, average);

            System.out.printf("Average duration: %.2f units (%.1f%% of estimate)%n",
                    average, (average / expectedProjectDuration) * 100);
            System.out.printf("Median duration: %.2f units (%.1f%% of estimate)%n",
                    median, (median / expectedProjectDuration) * 100);
            System.out.printf("Standard deviation: %.2f units (%.1f%%)%n",
                    stdDev, (stdDev / expectedProjectDuration) * 100);
        }
    }

    private static double calculateAverage(List<Double> values) {
        return values.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    private static double calculateMedian(List<Double> values) {
        List<Double> sorted = new ArrayList<>(values);
        Collections.sort(sorted);
        int size = sorted.size();

        if (size % 2 == 0) {
            return (sorted.get(size / 2 - 1) + sorted.get(size / 2)) / 2.0;
        } else {
            return sorted.get(size / 2);
        }
    }

    private static double calculateStandardDeviation(List<Double> values, double average) {
        double sumSquaredDiff = values.stream()
                .mapToDouble(v -> Math.pow(v - average, 2))
                .sum();
        return Math.sqrt(sumSquaredDiff / values.size());
    }

    private static int parseIntArgument(String[] args, int index, int defaultValue, String name) {
        if (args.length > index) {
            try {
                return Integer.parseInt(args[index]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid " + name + ": " + args[index] + ". Using default: " + defaultValue);
            }
        }
        return defaultValue;
    }

    private static String parseStringArgument(String[] args, int index, String defaultValue) {
        if (args.length > index) {
            return args[index];
        }
        return defaultValue;
    }
}
