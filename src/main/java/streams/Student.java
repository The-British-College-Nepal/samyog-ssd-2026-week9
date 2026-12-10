package streams;

/**
 * A student class for storing overall grades.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class Student {

    private final int id;
    private final String name;
    private final float grade;

    public Student(int id, String name, float grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return id + " Name : '" + name + "' Grade: " + grade;
    }
}
