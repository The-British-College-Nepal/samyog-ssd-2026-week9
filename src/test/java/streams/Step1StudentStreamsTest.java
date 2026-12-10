package streams;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #1: Student Stream Pipelines (map, sorted, average)")
public class Step1StudentStreamsTest {

    private List<Student> sampleStudents() {
        return List.of(
                new Student(1, "JJ. Jognson", 38),
                new Student(2, "P. Tibbs", 48),
                new Student(3, "W. Major", 28),
                new Student(4, "P. Turner", 60),
                new Student(5, "A. Ball", 20),
                new Student(6, "B. Smithy", 90),
                new Student(7, "R. Jules", 71),
                new Student(8, "T. Verne", 97)
        );
    }

    @Test
    @DisplayName("getUpperCaseSortedNames() maps names to uppercase and sorts alphabetically")
    void testUpperCaseSortedNames() {
        StreamAnalytics analytics = new StreamAnalytics();
        List<String> result = analytics.getUpperCaseSortedNames(sampleStudents());

        assertEquals(List.of(
                "A. BALL", "B. SMITHY", "JJ. JOGNSON", "P. TIBBS",
                "P. TURNER", "R. JULES", "T. VERNE", "W. MAJOR"
        ), result);
    }

    @Test
    @DisplayName("getAverageGrade() computes exact average grade using mapToDouble")
    void testAverageGrade() {
        StreamAnalytics analytics = new StreamAnalytics();
        assertEquals(56.5, analytics.getAverageGrade(sampleStudents()), 0.001);
        assertEquals(0.0, analytics.getAverageGrade(List.of()), 0.001);
    }
}
