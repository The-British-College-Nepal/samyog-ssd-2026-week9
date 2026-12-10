package streams;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #3: Git Revert Verification, Filter Threshold & Driver")
public class Step3RevertAndDriverTest {

    @Test
    @DisplayName("StreamConfig.GRADE_THRESHOLD is restored to 70 via git revert")
    void testGradeThresholdReverted() {
        assertEquals(70, StreamConfig.GRADE_THRESHOLD,
                "StreamConfig.GRADE_THRESHOLD is broken (999)! Find the bad commit with 'git log --oneline' and undo it safely with 'git revert <commit-hash>'.");
    }

    @Test
    @DisplayName("getHighScoringStudents() filters students with grade > 70")
    void testHighScoringStudents() {
        List<Student> students = List.of(
                new Student(1, "A. Ball", 20),
                new Student(2, "B. Smithy", 90),
                new Student(3, "R. Jules", 71),
                new Student(4, "T. Verne", 97)
        );
        StreamAnalytics analytics = new StreamAnalytics();
        List<Student> high = analytics.getHighScoringStudents(students);
        assertEquals(3, high.size(), "Expected 3 students with grade > 70");
    }

    @Test
    @DisplayName("Driver.main executes all stream pipelines cleanly")
    void testDriverExecution() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(out));
            assertDoesNotThrow(() -> Driver.main(new String[]{}));
        } finally {
            System.setOut(originalOut);
        }

        String output = out.toString();
        assertTrue(output.contains("B. SMITHY"));
        assertTrue(output.contains("Average grade: 56.5"));
    }
}
