package bd.edu.seu.mcpserversagain.mcp;

import bd.edu.seu.mcpserversagain.model.Task;
import bd.edu.seu.mcpserversagain.repository.TaskRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskMcpTools {

    private final TaskRepository taskRepository;

    public TaskMcpTools(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @McpTool(description = "Get a list of all tasks in the task manager")
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @McpTool(description = "Get a specific task by its ID")
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    @McpTool(description = "Create a new task with a title and an optional description")
    public Task createTask(String title, String description) {
        Task task = new Task(title, description);
        return taskRepository.save(task);
    }

    @McpTool(description = "Update an existing task's title, description, and completion status")
    public Task updateTask(Long id, String title, String description, Boolean completed) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if (optionalTask.isPresent()) {
            Task task = optionalTask.get();
            if (title != null) {
                task.setTitle(title);
            }
            if (description != null) {
                task.setDescription(description);
            }
            if (completed != null) {
                task.setCompleted(completed);
            }
            return taskRepository.save(task);
        }
        return null;
    }

    @McpTool(description = "Delete a task by its ID")
    public String deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return "Task deleted successfully.";
        } else {
            return "Task not found.";
        }
    }
}
