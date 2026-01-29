package fr.saikoda.projectsimulator;

import java.util.List;
import java.util.Random;

public class ProjectSimulator {

    private final List<ProbabilityEntry> distribution;
    private final int numberOfTasks;
    private final double baseTaskDuration;
    private final Random random;
    private final double totalWeight;

    public ProjectSimulator(List<ProbabilityEntry> distribution, int numberOfTasks, double baseTaskDuration) {
        this.distribution = distribution;
        this.numberOfTasks = numberOfTasks;
        this.baseTaskDuration = baseTaskDuration;
        this.random = new Random();
        this.totalWeight = distribution.stream().mapToDouble(ProbabilityEntry::weight).sum();
    }

    public double simulate() {
        double totalTime = 0.0;

        for (int i = 0; i < numberOfTasks; i++) {
            double percentage = selectWeightedPercentage();
            double taskDuration = baseTaskDuration * (percentage / 100.0);
            totalTime += taskDuration;
        }

        return totalTime;
    }

    private double selectWeightedPercentage() {
        double randomValue = random.nextDouble() * totalWeight;
        double cumulativeWeight = 0.0;

        for (ProbabilityEntry entry : distribution) {
            cumulativeWeight += entry.weight();
            if (randomValue <= cumulativeWeight) {
                return entry.percentage();
            }
        }

        // Fallback to last entry
        return distribution.getLast().percentage();
    }
}
