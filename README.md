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

## Architecture (MVC)

The program follows the Model-View-Controller architecture:

- **Model:** `Student`, `AssessmentService` and `StudentRepository`. They hold the data, the rules and the database access.
- **View:** `ConsoleView` is the only class that prints and reads from the user.
- **Controller:** `StudentController` controls the flow. It reads from the view, calls the model and sends the results back to the view.
- `Main` creates the three parts and starts the controller.


## Architecture Diagram

```mermaid
flowchart TD
    U[User] ==> V[ConsoleView - View]
    V ==> C[StudentController - Controller]
    C ==> S[AssessmentService - Model]
    S ==> R[StudentRepository - Model]
    R ==> D[(SQLite database alaas.db)]
```

## Class Diagram

```mermaid
classDiagram
    class Main
    class ConsoleView {
        +askName()
        +askScore(String skill)
        +showMessage(String message)
        +showReport()
        +showTotal(int total)
    }
    class StudentController {
        +start()
    }
    class AssessmentService {
        +checkName(String name)
        +parseScore(String input)
        +register(String name, Map scores)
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
        +getInstance()
        +getConnection()
    }
    class Student
    class RecommendationStrategy {
        <<interface>>
        +recommend(String skill, int score)
    }
    class ScoreRangeRecommendation

    Main ..> StudentController
    Main ..> ConsoleView
    StudentController ..> ConsoleView
    StudentController ..> AssessmentService
    AssessmentService ..> StudentRepository
    AssessmentService ..> RecommendationStrategy
    ScoreRangeRecommendation ..|> RecommendationStrategy
    StudentRepository ..> DatabaseConnection
    StudentRepository ..> Student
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

## Interface

The program has two interfaces: a simple window (`MainGui`) and a terminal version (`Main`). Both only talk to `AssessmentService`, so the window was added without changing the service or the repository. This shows the benefit of the layered architecture.

## How to Run

Requirements: JDK 23 or newer, and NetBeans (it includes Maven).

1. Download the project:e benefit of the layered architecture.

## How to Run2. In NetBeans, choose File, then Open Project, and select the(`MainGuifolder.
3. Wait until Maven finishes downloading the SQLite library.
4. Window version: right-clickMain`). Both onland choose Run File. Type a student name and six scores, then click Save student. Click Show report to see the results.
5. Terminal version: right-click window was aand choose Run File. Type a student name and six scores. Type (`MainGto see the reports.

The database filerfaces: a siis created automatically the first time the program runs.

## Future Work

- User roles such as teacher and student.
- Comparing two assessments over time.
- Charts for the skills.
- A web interface.
