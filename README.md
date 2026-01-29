# Project Simulator

Simulates a project with a given number of tasks, using a probability distribution to determine how long each task takes compared to its estimate.

## Usage

```
./gradlew run --args="<numberOfTasks> <numberOfRuns> <inputFile>"
```

| Argument | Default | Description |
|----------|---------|-------------|
| numberOfTasks | 1000 | Number of tasks to simulate |
| numberOfRuns | 1 | Number of simulation runs |
| inputFile | /values.csv | Path to the CSV file with probability distribution |

## Examples

### Run with defaults (1000 tasks, 1 run, values.csv)
```
./gradlew run --quiet
```

### Run with 500 tasks
```
./gradlew run --quiet --args="500"
```

### Run 100 simulations with 1000 tasks
```
./gradlew run --quiet --args="1000 100"
```

### Run with a different input file
```
./gradlew run --quiet --args="1000 100 /values-flatter.csv"
```

```
./gradlew run --quiet --args="1000 100 /values-short-tail.csv"
```

## Available input files

| File | Description |
|------|-------------|
| `/values.csv` | Default distribution with sharp peak at 100% and long tail to 1000% |
| `/values-flatter.csv` | Flatter peak spread across 100-120% |
| `/values-short-tail.csv` | Tail goes to 0 after 300% (no extreme values) |

## Output

Single run:
```
Total project duration: 2283.30 units
Average task duration: 2.28 units (228.3% of estimate)
```

Multiple runs:
```
Average duration: 2350.32 units (235.0% of estimate)
Median duration: 2355.75 units (235.6% of estimate)
Standard deviation: 72.42 units (7.2%)
```

## CSV format

The input CSV file uses:
- Tab separator
- European decimal format (comma as decimal separator)
- First column: percentage of original estimate
- Second column: probability weight

Example:
```
Différence norme (%)	Poids
100,00	30,00
110,00	28,00
120,00	25,00
```

## Remarques TODO
- modéliser taux de rejet (% de bugs)
- modéliser dépendences entre taches (taches bleues / rouges)
- taches de taille variable