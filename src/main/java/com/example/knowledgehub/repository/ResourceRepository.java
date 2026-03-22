package com.example.knowledgehub.repository;
import com.example.knowledgehub.model.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResourceRepository extends JpaRepository<Resource, Long> {
    boolean existsByTitle(String title);
}
