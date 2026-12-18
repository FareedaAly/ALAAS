# ALAAS

Arabic Language Assessment and Analytics System. A small Java terminal program that saves students and their skill scores in SQLite and shows a report for each student.

## Requirements

1. The program accepts a student name.
2. The program accepts a score from 0 to 100 for each of six skills: Speaking, Writing, Vocabulary, Grammar (Nahw), Reading and Listening.
3. Empty names and scores that are not numbers from 0 to 100 are rejected with a message.
4. A student name entered twice is saved only once.
5. The program saves every student and their scores in a SQLite database.
6. The user can enter as many students as they want.
7. When the user types exit, the program stops asking for input.
8. For each student, the program shows the overall average, the strongest skill, the weakest skill and one recommendation.
9. The program shows the total number of registered students.


## Design Principles (SOLID)

Each class has one job:

- `Student` only holds the data of a student.
-class has one job:

-only talks to the database.
-
Each class has one jonly has the rules and the calculations.
-as one jonly handles input and output.

Design improvement: at first the recommendation rules were written insidetudentRepository` onl I moved them into a separate
Each class has one job:

interface with the classLID)

Each class has one job Now new rules can be added by writing a new class, without changing the service. This follows the Open/Closed principle.

## Design Patterns

-abase.
- `AssessmentService` ## Design Principles has only one instance, and every part of the program asks it for the connection. This keeps the database settings in one place.
-alks to the database.
- `A## Design Principlesgivessign Prione simple entry point.OLID)

Edoes not know anything about the database or the calculations.
-t` only holds the data of a ## Design Principles (SOLlets the program change the recommendation rules without changing the service.

## Architecture

The program has four layers. Each layer only talks to the layer next to it:

1. Console (`Main`): asks for input and prints messages and reports.
2. Service (`AssessmentService`): checks the input, calculates the results and chooses the recommendation.
3. Repository (`StudentRepository`): saves and reads the data.
4. SQLite database (`alaas.db`): stores the students and their scores.

`Student` is the data class that moves between the layers.
## Architecture Diagram
```mermaid
flowchart TD
    A[“Main (Console)”] ==> B[“AssessmentService (Business logic)”]
    B ==> C[“StudentRepository (Data access)”]
    C ==> D[(“SQLite database: alaas.db”)]
```

## Class Diagram
```mermaid
classDiagram
    class Main {
        +main(String[] args)
    }
    class AssessmentService {
        +checkName(String name)
        +parseScore(String input)
        +register(String name, Map scores)
        +getAllStudents()
        +getTotalStudents()
        +average(Student student)
        +strongestSkill(Student student)
        +weakestSkill(Student student)
        +recommendation(Student student)
    }
    class StudentRepository {
        +existsByName(String name)
        +save(Student student)
        +findAll()
        +count()
    }
    class DatabaseConnection {
        -instance
        +getInstance()
        +getConnection()
    }
    class Student {
        -id
        -name
        -scores
        +getId()
        +getName()
        +getScores()
    }
    class RecommendationStrategy {
        <<interface>>
        +recommend(String skill, int score)
    }
    class ScoreRangeRecommendation

    Main ..> AssessmentService
    AssessmentService ..> StudentRepository
    AssessmentService ..> RecommendationStrategy
    ScoreRangeRecommendation ..|> RecommendationStrategy
    StudentRepository ..> DatabaseConnection
    StudentRepository ..> Student
    AssessmentService ..> Student
```
## Architectural Decisions

| Decision | Other options | Reason |
|-|-|-|
| Java | Python | I know Java well, and it is the language of the model project |
| SQLite | A text file, MySQL | The data is saved in one file and there is no server to install |
| Terminal program | Desktop or web interface | The goal is the design and the architecture, not the interface |
| Layers (Console, Service, Repository, Database) | All the code in Main | Each part has one job, and one layer can change without changing the others |
| Strategy for the recommendation rules | if and else inside the service | New rules can be added without changing the service |
| Singleton for the database connection | Creating the connection in every method | The database settings are kept in one place |
| Duplicate names are rejected | Saving the same name twice | The student count stays correct |

