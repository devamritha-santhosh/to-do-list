package com.ty.to_do_list;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUser(User user);

    // Method for search functionality
    List<Task> findByUserAndDescriptionContainingIgnoreCase(User user, String keyword);
}