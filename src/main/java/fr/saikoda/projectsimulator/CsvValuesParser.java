package fr.saikoda.projectsimulator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvValuesParser {

    private final String resourcePath;

    public CsvValuesParser(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public List<ProbabilityEntry> parse() {
        List<ProbabilityEntry> entries = new ArrayList<>();

        try (InputStream is = getClass().getResourceAsStream(resourcePath);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {

            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue; // Skip header
                }

                String[] parts = line.split("\t");
                if (parts.length >= 2) {
                    double percentage = parseEuropeanDouble(parts[0]);
                    double weight = parseEuropeanDouble(parts[1]);

                    if (weight > 0) {
                        entries.add(new ProbabilityEntry(percentage, weight));
                    }
                }
            }
        } catch (IOException | NullPointerException e) {
            System.err.println("Error reading " + resourcePath + ": " + e.getMessage());
        }

        return entries;
    }

    private double parseEuropeanDouble(String value) {
        return Double.parseDouble(value.trim().replace(",", "."));
    }
}
