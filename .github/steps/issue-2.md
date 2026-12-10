### 🎯 Objective
Implement the numeric Stream pipelines in [`StreamAnalytics.java`](src/main/java/streams/StreamAnalytics.java) AND practice **`git stash`**.

---

### 📋 Part A: Java Numeric Streams (`StreamAnalytics.java`)
1. **`getCubesInRange(int startInclusive, int endInclusive)`**
   - Use `IntStream.rangeClosed(startInclusive, endInclusive).map(n -> n * n * n).boxed().collect(Collectors.toList())`.
2. **`generateUniqueRandoms(int count)`**
   - Use `Stream.generate(Math::random).map(n -> (int)(n * 5 + 1)).limit(count).distinct().collect(Collectors.toList())`.
   - *(Note: `limit()` must come BEFORE `distinct()`, otherwise an infinite stream will hang or run slowly!)*

---

### 🧳 Part B: Git Skill Focus — `git stash`
Practice shelving uncommitted work cleanly:
1. Create your branch: `git checkout -b fix/issue-2-numeric-streams`
2. Start editing `StreamAnalytics.java` (leave uncommitted changes in your working tree).
3. Suppose a teammate asks you to check `main` right now! Run:
   ```bash
   git stash push -m "wip: numeric streams"
   git checkout main
   git pull origin main
   ```
4. Switch back to your branch and restore your shelved changes:
   ```bash
   git checkout fix/issue-2-numeric-streams
   git stash pop
   ```
5. Finish `StreamAnalytics.java`, verify (`mvn test -Dtest=Step1StudentStreamsTest,Step2NumericStreamsTest`), push, and merge PR into `main` (`Closes #2`)!
