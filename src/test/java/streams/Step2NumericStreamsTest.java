package streams;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #2: Numeric Streams (IntStream & Stream.generate)")
public class Step2NumericStreamsTest {

    @Test
    @DisplayName("getCubesInRange(90, 100) returns cubes for 90..100 inclusive")
    void testCubesInRange() {
        StreamAnalytics analytics = new StreamAnalytics();
        List<Integer> cubes = analytics.getCubesInRange(90, 100);

        assertEquals(11, cubes.size(), "Range 90..100 inclusive must have 11 elements");
        assertEquals(90 * 90 * 90, cubes.get(0));
        assertEquals(100 * 100 * 100, cubes.get(10));
    }

    @Test
    @DisplayName("generateUniqueRandoms() returns distinct values strictly within 1..5")
    void testGenerateUniqueRandoms() {
        StreamAnalytics analytics = new StreamAnalytics();
        List<Integer> randoms = analytics.generateUniqueRandoms(15);

        assertFalse(randoms.isEmpty(), "Should generate at least 1 value");
        assertTrue(randoms.size() <= 5, "Distinct values in 1..5 cannot exceed 5");
        assertEquals(new HashSet<>(randoms).size(), randoms.size(), "All returned values must be distinct");
        for (int val : randoms) {
            assertTrue(val >= 1 && val <= 5, "Value must be in range 1..5, got: " + val);
        }
    }
}
