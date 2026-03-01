package com.fitmeals.mealservice.dto.response;

import com.fitmeals.mealservice.entity.AllergenTag;
import com.fitmeals.mealservice.entity.Meal;
import com.fitmeals.mealservice.entity.MealCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MealResponse {

    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private BigDecimal price;
    private Integer calories;
    private Integer proteinGrams;
    private Integer carbsGrams;
    private Integer fatGrams;
    private Integer servingWeightGrams;
    private MealCategory category;
    private Set<AllergenTag> allergenTags;
    private Set<String> ingredients;
    private boolean available;
    private Integer dailyStockLimit;
    private LocalDateTime createdAt;

    public static MealResponse from(Meal meal) {
        return MealResponse.builder()
                .id(meal.getId())
                .name(meal.getName())
                .description(meal.getDescription())
                .imageUrl(meal.getImageUrl())
                .price(meal.getPrice())
                .calories(meal.getCalories())
                .proteinGrams(meal.getProteinGrams())
                .carbsGrams(meal.getCarbsGrams())
                .fatGrams(meal.getFatGrams())
                .servingWeightGrams(meal.getServingWeightGrams())
                .category(meal.getCategory())
                .allergenTags(meal.getAllergenTags())
                .ingredients(meal.getIngredients())
                .available(meal.isAvailable())
                .dailyStockLimit(meal.getDailyStockLimit())
                .createdAt(meal.getCreatedAt())
                .build();
    }
}
