package com.fitmeals.mealservice.dto.request;

import com.fitmeals.mealservice.entity.AllergenTag;
import com.fitmeals.mealservice.entity.MealCategory;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Set;

@Data
public class MealRequest {

    @NotBlank(message = "Meal name is required")
    private String name;

    private String description;

    private String imageUrl;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;

    @NotNull(message = "Calories are required")
    @Min(value = 1, message = "Calories must be positive")
    private Integer calories;

    @NotNull(message = "Protein is required")
    @Min(value = 0, message = "Protein must be 0 or more")
    private Integer proteinGrams;

    @NotNull(message = "Carbs are required")
    @Min(value = 0, message = "Carbs must be 0 or more")
    private Integer carbsGrams;

    @NotNull(message = "Fat is required")
    @Min(value = 0, message = "Fat must be 0 or more")
    private Integer fatGrams;

    private Integer servingWeightGrams;

    @NotNull(message = "Category is required")
    private MealCategory category;

    private Set<AllergenTag> allergenTags;

    private Set<String> ingredients;

    private Integer dailyStockLimit;
}
