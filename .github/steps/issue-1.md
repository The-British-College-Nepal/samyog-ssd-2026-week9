### 🎯 Objective
Implement the Student Stream pipelines in [`StreamAnalytics.java`](src/main/java/streams/StreamAnalytics.java) AND organize your work on a **GitHub Project Kanban Board**.

---

### 📋 Part A: GitHub Projects (Kanban Board Setup)
1. On GitHub, go to your repository's **Projects** tab $\rightarrow$ **Link a project** $\rightarrow$ **New project** (choose **Board** layout).
2. Set up 4 columns: `Todo`, `In Progress`, `In Review`, `Done`.
3. Add this Issue (`#1`) to your project board and drag it to **`In Progress`**!

---

### 📋 Part B: Java Streams (`StreamAnalytics.java`)
1. **`getUpperCaseSortedNames(List<Student> students)`**
   - Stream over `students`, map each `Student` to `s.getName().toUpperCase()`, `.sorted()`, and `.collect(Collectors.toList())`.
2. **`getAverageGrade(List<Student> students)`**
   - Use `.stream().mapToDouble(Student::getGrade).average().orElse(0.0)`.

---

### 🌿 Workflow
1. Branch: `git checkout -b fix/issue-1-student-streams`
2. Test locally: `mvn test -Dtest=Step1StudentStreamsTest`
3. Commit (`Closes #1`), push, move card to **`In Review`**, open a PR, and merge into `main`!
