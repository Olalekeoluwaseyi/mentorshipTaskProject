import java.util.ArrayList;
import java.util.List;

public class TaskOperation {

    private List<Task> tasks = new ArrayList<>();


    public void displayAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("The Task is Empty");
            return;
        }

        for (Task task : tasks){
            System.out.println(task);
        }
    }

    public void addTask(Long id, String title, TaskPriority status) {
        try{
                if (title == null || title.isBlank()) {
                    throw new IllegalArgumentException("Title is Empty");
                }
                tasks.add(new Task(id, title, status));
        } catch (IllegalArgumentException e) {
            System.out.println("The Task Title is invalid:  " + e.getMessage());
        }

    }

    public Task getTaskById(Long id){
        for (Task task : tasks){
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }

    public List<Task> filterByStatus(TaskPriority status){
        List<Task> filteredTasks = new ArrayList<>();
        for (Task task : tasks){
            if (task.getPriority() == status) {
                filteredTasks.add(task);
            }
        }
        return filteredTasks;
    }
}
