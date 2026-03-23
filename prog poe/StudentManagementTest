/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testing;

/**
 *
 * @author Nicollette Bullet
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentManagerTest {

    @Test
    void testAddStudent() {
        StudentManager manager = new StudentManager();
        manager.addStudent("John Doe", 20, "S001");
        assertEquals(1, manager.students.size());
        assertEquals("John Doe", manager.students.get(0).getName());
    }

    @Test
    void testDisplayStudents() {
        StudentManager manager = new StudentManager();
        manager.addStudent("Jane Doe", 22, "S002");
        assertEquals("ID: S002, Name: Jane Doe, Age: 22", manager.students.get(0).toString());
    }
}

