import taskmanagement.*;
import java.util.Date;

public class TaskManagerTest {
    public static void main(String[] args) throws Exception {
        TaskManager manager = TaskManager.getInstance();
        User user = new User("U1", "Alice");
        Task task = new Task("T1", "Demo", "Test", new Date(), TaskStatus.PENDING, TaskPriority.HIGH, null);
        manager.addUser(user);
        manager.addTask(task);
        manager.assignTaskToUser("T1", "U1");
        if (manager.getTask("T1").getAssignedUser() != user) {
            throw new AssertionError("Assignment was lost");
        }
        try {
            manager.addTask(task);
            throw new AssertionError("Duplicate task accepted");
        } catch (IllegalArgumentException expected) {
            // The original task must still be removable.
        }
        manager.removeTask("T1");
        if (!manager.listAllTasks().isEmpty() || manager.getUser("U1") != user) {
            throw new AssertionError("Removal changed the wrong collection");
        }
    }
}
