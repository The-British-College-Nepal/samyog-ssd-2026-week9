package streams;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Functional Stream pipelines for Student analytics and numeric streams.
 *
 * Task 1 (Issue #1): Complete Question 1 methods (filter, map, sorted, average).
 * Task 2 (Issue #2): Complete Question 2 methods (IntStream cubes, random unique stream).
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class StreamAnalytics {

    /**
     * Question 1.2: Returns students with grade strictly greater than StreamConfig.GRADE_THRESHOLD.
     *
     * @param students list of students
     * @return filtered list of high-scoring students
     */
    public List<Student> getHighScoringStudents(List<Student> students) {
        if (students == null) {
            return Collections.emptyList();
        }
        return students.stream()
                .filter(s -> s != null && s.getGrade() > StreamConfig.GRADE_THRESHOLD)
                .collect(Collectors.toList());
    }

    /**
     * Question 1.3: Returns student names converted to UPPERCASE and sorted alphabetically.
     *
     * @param students list of students
     * @return sorted uppercase names
     */
    public List<String> getUpperCaseSortedNames(List<Student> students) {
        if (students == null) {
            return Collections.emptyList();
        }
        return students.stream()
                .filter(s -> s != null && s.getName() != null)
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Question 1.4: Computes the average grade across all students (0.0 if empty).
     *
     * @param students list of students
     * @return average grade
     */
    public double getAverageGrade(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .filter(s -> s != null)
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    /**
     * Question 2.1: Computes cubes (n * n * n) for integers in [startInclusive, endInclusive].
     *
     * @param startInclusive start value (e.g. 90)
     * @param endInclusive   end value (e.g. 100)
     * @return list of cubes
     */
    public List<Integer> getCubesInRange(int startInclusive, int endInclusive) {
        if (startInclusive > endInclusive) {
            return Collections.emptyList();
        }
        return IntStream.rangeClosed(startInclusive, endInclusive)
                .map(n -> n * n * n)
                .boxed()
                .collect(Collectors.toList());
    }

    /**
     * Question 2.3: Generates 'count' random integers in range 1..5 with duplicates removed.
     * IMPORTANT: Apply limit(count) BEFORE distinct()!
     *
     * @param count number of random draws before deduplication
     * @return list of unique random numbers in [1, 5]
     */
    public List<Integer> generateUniqueRandoms(int count) {
        if (count <= 0) {
            return Collections.emptyList();
        }
        return Stream.generate(Math::random)
                .map(n -> (int) (n * 5 + 1))
                .limit(count)
                .distinct()
                .collect(Collectors.toList());
    }
}