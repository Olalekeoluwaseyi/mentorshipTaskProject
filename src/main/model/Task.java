package main.model;

public class Task {
    private Long id;
    private String title;
    private TaskPriority priority;
    private TaskStatus status;

    public Task(Long id, String title, TaskPriority priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.status = TaskStatus.PENDING;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public TaskPriority getPriority() {
        return priority;
    }
    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public TaskStatus getStatus() {
        return status;
    }
    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', priority=" + priority + ", status=" + status + "}";
    }
}