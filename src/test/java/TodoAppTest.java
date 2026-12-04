import org.example.TodoApp;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TodoAppTest {

    @Test
    void testAddTask() {
        TodoApp app = new TodoApp();
        app.addTask("Тестовая задача");
        assertEquals(1, app.getTasks().size());
        assertEquals("Тестовая задача", app.getTasks().get(0).getDescription());
    }

    @Test
    void testCompleteTask() {
        TodoApp app = new TodoApp();
        app.addTask("Задача 1");

        // Успешное выполнение
        boolean result = app.completeTask(1);
        assertTrue(result);
        assertTrue(app.getTasks().get(0).isCompleted());

        // Попытка выполнить несуществующую задачу
        assertFalse(app.completeTask(99));
    }
}