# Student Record Management (Core Java)

Compile and run:

    javac *.java
    java Main

Data is saved automatically to `students.csv` in the working directory.

| File | Role |
|------|------|
| Student.java | Model (encapsulation, Comparable, CSV conversion) |
| StudentException.java | Custom checked exception |
| FileStorage.java | File handling (BufferedReader / PrintWriter, try-with-resources) |
| StudentManager.java | Logic + Collections (HashMap, List, Comparator, streams) |
| Main.java | Console menu and validated input |
