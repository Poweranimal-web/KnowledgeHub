package com.example.knowledgehub.service;

import com.example.knowledgehub.model.Resource;
import com.example.knowledgehub.repository.ResourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class KnowledgeParser {
    private final ResourceRepository repo;

    public KnowledgeParser(ResourceRepository repo) { this.repo = repo; }

    public int fetchAndSave() {
        RestTemplate restTemplate = new RestTemplate();
        // Парсинг JSON через Jackson [cite: 10]
        Map<String, Object>[] posts = restTemplate.getForObject("https://jsonplaceholder.typicode.com/posts?_limit=5", Map[].class);
        int added = 0;
        if (posts != null) {
            for (Map<String, Object> post : posts) {
                if (!repo.existsByTitle((String) post.get("title"))) {
                    Resource r = new Resource();
                    r.setTitle((String) post.get("title"));
                    r.setContent((String) post.get("body"));
                    repo.save(r);
                    added++;
                }
            }
        }
        return added;
    }
}