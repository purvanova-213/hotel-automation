# Hotel Automation

## Requirements

- JDK 21+
- Maven 3.9+

## Build & Run

Run the program:

```bash
mvn compile exec:java
```

Run the tests:

```bash
mvn test
```

## Note on the default output

At the default state each floor draws 40 against a 35 budget, so it looks like
it's over budget. This is intentional and matches the sample output in the
problem statement. BudgetRule only switches off ACs in unoccupied sub corridors
when the floor actually has motion, so an idle floor is left as-is. To always
enforce the cap instead, remove the motion check at the top of BudgetRule.
