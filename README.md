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
