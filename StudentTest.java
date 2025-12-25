import static org.junit.Assert.*;
import org.junit.Test;

public class StudentTest {

    @Test
    public void testAddStudent() {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.addStudent(1001, "Aman", "A1");

        try {
            Student s = sms.searchStudent(1001);
            assertEquals("Aman", s.getName());
            assertEquals("A1", s.getBatch());
        } catch (Exception e) {
            fail("Student should exist.");
        }
    }

    @Test
    public void testSearchStudent() {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.addStudent(1002, "Sami", "B2");

        try {
            Student s = sms.searchStudent(1002);
            assertEquals("Sami", s.getName());
            assertEquals("B2", s.getBatch());
        } catch (Exception e) {
            fail("Student should be found.");
        }
    }

    @Test
    public void testSearchNotFound() {
        StudentManagementSystem sms = new StudentManagementSystem();

        try {
            sms.searchStudent(9999);
            fail("Exception should be thrown");
        } catch (StudentNotFoundException e) {
            assertTrue(true);
        }
    }

    @Test
    public void testUpdateStudent() {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.addStudent(1003, "Miki", "C3");
        sms.updateStudent(1003, "Miki Updated", "C4");

        try {
            Student s = sms.searchStudent(1003);
            assertEquals("Miki Updated", s.getName());
            assertEquals("C4", s.getBatch());
        } catch (Exception e) {
            fail("Updated student should be found.");
        }
    }

    @Test
    public void testDeleteStudent() {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.addStudent(1004, "Sara", "D1");
        sms.deleteStudent(1004);

        try {
            sms.searchStudent(1004);
            fail("Student should be deleted.");
        } catch (StudentNotFoundException e) {
            assertTrue(true);
        }
    }
}


