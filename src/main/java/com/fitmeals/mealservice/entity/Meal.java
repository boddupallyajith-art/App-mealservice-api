package com.fitmeals.mealservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "meals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Meal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    private String imageUrl;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Macros per serving
    @Column(nullable = false)
    private Integer calories;

    @Column(nullable = false)
    private Integer proteinGrams;

    @Column(nullable = false)
    private Integer carbsGrams;

    @Column(nullable = false)
    private Integer fatGrams;

    private Integer servingWeightGrams;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MealCategory category;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "meal_allergen_tags", joinColumns = @JoinColumn(name = "meal_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "tag")
    @Builder.Default
    private Set<AllergenTag> allergenTags = new HashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "meal_ingredients", joinColumns = @JoinColumn(name = "meal_id"))
    @Column(name = "ingredient")
    @Builder.Default
    private Set<String> ingredients = new HashSet<>();

    private boolean available = true;

    // How many servings can be made today (kitchen stock)
    private Integer dailyStockLimit;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
