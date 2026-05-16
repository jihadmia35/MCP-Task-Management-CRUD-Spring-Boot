package bd.edu.seu.mcpserversagain.repository;

import bd.edu.seu.mcpserversagain.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}
