### 🎯 Objective
Implement `getHighScoringStudents(...)` in [`StreamAnalytics.java`](src/main/java/streams/StreamAnalytics.java) AND safely undo a planted regression commit using **`git revert`**.

---

### 📋 Part A: Implement Filter Pipeline
In `StreamAnalytics.java`, complete `getHighScoringStudents(List<Student> students)`:
```java
return students.stream()
        .filter(s -> s.getGrade() > StreamConfig.GRADE_THRESHOLD)
        .collect(Collectors.toList());
```

---

### ⏪ Part B: Git Skill Focus — `git revert` (Safe Undo on Shared History)
Run `mvn test` right now — **it FAILS** because `StreamConfig.GRADE_THRESHOLD` was accidentally changed to `999` in an earlier commit on `main`!

**Do NOT manually edit `StreamConfig.java` or use `git reset --hard`!** Instead, use `git revert` to safely undo the bad commit in shared history:
1. Sync `main` and create your branch:
   ```bash
   git checkout main
   git pull origin main
   git checkout -b fix/issue-3-revert-threshold
   ```
2. Inspect commit history to find the broken commit hash:
   ```bash
   git log --oneline -n 10
   ```
   Look for `"chore: broken threshold experiment (REVERT ME)"`.
3. Safely revert that commit:
   ```bash
   git revert <commit-hash> --no-edit
   ```
4. Verify all tests pass locally:
   ```bash
   mvn test
   ```
5. Push and merge into `main` (`Closes #3`), and move your card to **`Done`** on your GitHub Project board!
