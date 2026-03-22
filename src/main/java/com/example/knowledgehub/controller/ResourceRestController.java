package com.example.knowledgehub.controller;
import com.example.knowledgehub.model.Resource;
import com.example.knowledgehub.repository.ResourceRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class ResourceRestController {
    private final ResourceRepository repo;
    public ResourceRestController(ResourceRepository repo) { this.repo = repo; }

    @GetMapping @PostMapping
    public List<Resource> getAll() { return repo.findAll(); } // Read [cite: 14]

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); } // Delete [cite: 14]

    @PutMapping("/{id}")
    public Resource update(@PathVariable Long id, @RequestBody Resource details) { // Update [cite: 14]
        Resource r = repo.findById(id).orElseThrow();
        r.setTitle(details.getTitle());
        r.setContent(details.getContent());
        return repo.save(r);
    }
}
