package streams;

import java.util.ArrayList;
import java.util.List;

/**
 * Driver demonstrating Java 8+ Functional Style Programming & Streams.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Driver {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "JJ. Jognson", 38));
        students.add(new Student(2, "P. Tibbs", 48));
        students.add(new Student(3, "W. Major", 28));
        students.add(new Student(4, "P. Turner", 60));
        students.add(new Student(5, "A. Ball", 20));
        students.add(new Student(6, "B. Smithy", 90));
        students.add(new Student(7, "R. Jules", 71));
        students.add(new Student(8, "T. Verne", 97));

        StreamAnalytics analytics = new StreamAnalytics();

        System.out.println("All students:");
        students.forEach(System.out::println);

        System.out.println("\nStudents with grade > " + StreamConfig.GRADE_THRESHOLD + ":");
        analytics.getHighScoringStudents(students).forEach(System.out::println);

        System.out.println("\nUppercase sorted names:");
        System.out.println(analytics.getUpperCaseSortedNames(students));

        System.out.println("\nAverage grade: " + analytics.getAverageGrade(students));

        System.out.println("\nCubes 90..100:");
        analytics.getCubesInRange(90, 100).forEach(System.out::println);

        System.out.println("\nUnique random numbers (1..5):");
        analytics.generateUniqueRandoms(10).forEach(n -> System.out.println("Next value is : " + n));
    }
}
