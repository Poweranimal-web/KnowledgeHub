package com.example.knowledgehub.controller;

import com.example.knowledgehub.model.Resource;
import com.example.knowledgehub.repository.ResourceRepository;
import com.example.knowledgehub.service.KnowledgeParser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // ЦЕЙ ІМПОРТ ВИПРАВЛЯЄ ПОМИЛКУ

@Controller
public class WebController {
    private final ResourceRepository repo;
    private final KnowledgeParser parser;

    public WebController(ResourceRepository repo, KnowledgeParser parser) {
        this.repo = repo;
        this.parser = parser;
    }

    @GetMapping("/") // Читання (CRUD: Read)
    public String index(Model model) {
        model.addAttribute("resources", repo.findAll());
        return "index";
    }

    @GetMapping("/new") // Форма для створення (CRUD: Create)
    public String showAddForm(Model model) {
        model.addAttribute("resource", new Resource());
        model.addAttribute("pageTitle", "Додати новий ресурс");
        return "edit";
    }

    @GetMapping("/edit/{id}") // Форма для оновлення (CRUD: Update)
    public String showEditForm(@PathVariable Long id, Model model) {
        Resource resource = repo.findById(id).orElseThrow();
        model.addAttribute("resource", resource);
        model.addAttribute("pageTitle", "Редагувати ресурс");
        return "edit";
    }

    @PostMapping("/save") // Збереження (CRUD: Create/Update)
    public String save(@ModelAttribute Resource resource) {
        repo.save(resource);
        return "redirect:/";
    }

    @PostMapping("/web-delete/{id}") // Видалення (CRUD: Delete)
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/fetch") // FETCH: Робота парсера
    public String runFetch(RedirectAttributes redirectAttributes) {
        int added = parser.fetchAndSave();
        redirectAttributes.addFlashAttribute("msg", "Парсер успішно додав " + added + " записів!");
        return "redirect:/";
    }
}