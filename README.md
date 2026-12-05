# A2-25258826 — PROG2004 Assessment 2

A theme park attraction and visitor management backbone, built with Java. The
system models staff and visitors, rides and shows, waiting lines, visit
histories, park-wide reporting, file backup/restore, and concurrent operation
of multiple attractions. There is no UI; the `main` method runs a scripted
simulation that prints normal and refusal/error cases to the console.

- Name: Jiao
- SCU account: 25258826

## Project structure

```
A2-25258826/
└── src/
    ├── AssignmentTwo.java              # main method: scripted demonstration (Parts 1–8)
    ├── CrewMember.java                      # park staff member (Part 1)
    ├── Guest.java                    # visitor, Comparable by age (Part 1)
    ├── InspectableItem.java                # contract for safety-inspectable items (Part 2)
    ├── Site.java                 # abstract base class for all attractions (Part 2)
    ├── ThrillRide.java                       # subclass: ride, inspectable (Parts 2, 5)
    ├── StageShow.java                       # subclass: show, runs to an empty house (Parts 2, 5)
    ├── Restroom.java                     # facility, inspectable, not an attraction (Part 2)
    ├── NameThenMembershipComparator.java   # second ordering: name then membership level (Part 4)
    ├── Resort.java                       # registry: HashMap lookup, HashSet distinct count (Part 6)
    └── ResortBackup.java                 # file backup/restore with error handling (Part 7)
```

## How to compile and run

From the project root (`A2-25258826`):

```
javac -encoding UTF-8 -d out src\*.java
java -cp out AssignmentTwo
```

Or open the folder in VS Code with the Java extension pack and run
`AssignmentTwo` directly.

## Concept map (Modules 3–6)

| Part | Module | Key concept |
| --- | --- | --- |
| 1 People | M3 | Encapsulation, `Comparable`, `equals`/`hashCode`, overloaded constructors |
| 2 Sites | M3 | Abstract class, inheritance, polymorphism, interface |
| 3 Waiting line | M3–M4 | `ArrayDeque` FIFO queue |
| 4 History | M3–M4 | `ArrayList`, `contains`, `Comparator`, `Collections.sort` |
| 5 Operating | M3–M4 | Template method, per-cycle capacity, cycle count |
| 6 Resort | M3–M4 | `HashMap` lookup, `HashSet` distinct visitors |
| 7 Backup/restore | M5 | File I/O, exception handling, try-with-resources |
| 8 Concurrency | M6 | `ExecutorService` thread pool, `synchronized`, `awaitTermination` |

## Submission checklist

- [x] Java project with all source files (`src/`)
- [x] GitHub repository: https://github.com/Jiao-25258826/A2-25258826
- [ ] WakaTime report / screenshots attached as `A2-25258826-WakaTime.png/jpg/pdf`
- [x] Short demonstration video link: https://scuonline-my.sharepoint.com/:v:/g/personal/c_jiao_11_student_scu_edu_au/IQAymHGbbTE4Qbuz8St7zikiAR9p2cyGQE5jboQBe9rBgII?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=emtbct
- [ ] GenAI declaration statement included in the submission comments


