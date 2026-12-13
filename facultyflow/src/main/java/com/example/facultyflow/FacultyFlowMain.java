package com.example.facultyflow;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@RequestMapping("/api/tasks")
public class FacultyFlowMain {

    private List<Task> tasks = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    public static void main(String[] args) {
        SpringApplication.run(FacultyFlowMain.class, args);
    }

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        task.setId(idCounter.getAndIncrement());
        tasks.add(task);
        return task;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable int id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable int id, @RequestBody Task updatedTask) {

        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setTitle(updatedTask.getTitle());
                task.setDescription(updatedTask.getDescription());
                task.setCategory(updatedTask.getCategory());
                task.setDueDate(updatedTask.getDueDate());
                task.setStatus(updatedTask.getStatus());
                return task;
            }
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id) {

        boolean removed = tasks.removeIf(task -> task.getId() == id);

        if (removed) {
            return "Task deleted successfully!";
        }

        return "Task not found!";
    }
}

class Task {
    private int id;
    private String title;
    private String description;
    private String category;
    private String dueDate;
    private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
