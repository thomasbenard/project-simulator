# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build and Run Commands

```bash
# Build
./gradlew build

# Run with defaults (1000 tasks, 1 run, /values.csv)
./gradlew run --quiet

# Run with arguments: <numberOfTasks> <numberOfRuns> <inputFile>
./gradlew run --quiet --args="1000 100 /values-flatter.csv"

# Run tests
./gradlew test
```

## Architecture

Monte Carlo simulation tool for estimating project duration based on probability distributions.

**Main** - Entry point, parses CLI arguments, orchestrates simulation runs, calculates and displays statistics (average, median, standard deviation) for multiple runs.

**ProjectSimulator** - Core simulation logic. Takes a probability distribution and simulates N tasks, using weighted random selection to determine each task's actual duration as a percentage of its estimate.

**CsvValuesParser** - Parses CSV files from resources. Handles European decimal format (comma as decimal separator) and tab-separated columns.

**ProbabilityEntry** - Record holding a percentage value and its probability weight.

## CSV Format

Input files use tab separator with European decimals:
- Column 1: percentage of original estimate (e.g., 100,00 = 100%)
- Column 2: probability weight for weighted random selection

Distribution files are in `src/main/resources/`.
