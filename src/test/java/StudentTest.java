import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentTest {
    @Test
    void returnsStudentId() {
        assertEquals(101, new Student(101, "Sample", "BCA").getId());
    }

    @Test
    void displaysStudentDetails() {
        assertEquals("ID: 101 | Name: Sample | Course: BCA",
                new Student(101, "Sample", "BCA").toString());
    }
}
