package com.example.knowledgehub.model;
import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor
public class Resource {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 2000)
    private String content;

    @ManyToOne // Зв'язок з категорією 
    @JoinColumn(name = "category_id")
    private Category category;
}
