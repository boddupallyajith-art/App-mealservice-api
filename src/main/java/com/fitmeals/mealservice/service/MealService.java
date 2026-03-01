package com.fitmeals.mealservice.service;

import com.fitmeals.mealservice.dto.request.MealRequest;
import com.fitmeals.mealservice.dto.response.MealResponse;
import com.fitmeals.mealservice.dto.response.PagedResponse;
import com.fitmeals.mealservice.entity.Meal;
import com.fitmeals.mealservice.entity.MealCategory;
import com.fitmeals.mealservice.exception.MealNotFoundException;
import com.fitmeals.mealservice.repository.MealRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class MealService {

    private final MealRepository mealRepository;

    // ── Admin operations ──────────────────────────────────────────

    @Transactional
    public MealResponse createMeal(MealRequest request) {
        Meal meal = Meal.builder()
                .name(request.getName())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .price(request.getPrice())
                .calories(request.getCalories())
                .proteinGrams(request.getProteinGrams())
                .carbsGrams(request.getCarbsGrams())
                .fatGrams(request.getFatGrams())
                .servingWeightGrams(request.getServingWeightGrams())
                .category(request.getCategory())
                .allergenTags(request.getAllergenTags() != null ? request.getAllergenTags() : new HashSet<>())
                .ingredients(request.getIngredients() != null ? request.getIngredients() : new HashSet<>())
                .dailyStockLimit(request.getDailyStockLimit())
                .available(true)
                .build();

        return MealResponse.from(mealRepository.save(meal));
    }

    @Transactional
    public MealResponse updateMeal(Long id, MealRequest request) {
        Meal meal = findById(id);

        meal.setName(request.getName());
        meal.setDescription(request.getDescription());
        meal.setImageUrl(request.getImageUrl());
        meal.setPrice(request.getPrice());
        meal.setCalories(request.getCalories());
        meal.setProteinGrams(request.getProteinGrams());
        meal.setCarbsGrams(request.getCarbsGrams());
        meal.setFatGrams(request.getFatGrams());
        meal.setServingWeightGrams(request.getServingWeightGrams());
        meal.setCategory(request.getCategory());
        meal.setAllergenTags(request.getAllergenTags() != null ? request.getAllergenTags() : new HashSet<>());
        meal.setIngredients(request.getIngredients() != null ? request.getIngredients() : new HashSet<>());
        meal.setDailyStockLimit(request.getDailyStockLimit());

        return MealResponse.from(mealRepository.save(meal));
    }

    @Transactional
    public MealResponse toggleAvailability(Long id) {
        Meal meal = findById(id);
        meal.setAvailable(!meal.isAvailable());
        return MealResponse.from(mealRepository.save(meal));
    }

    @Transactional
    public void deleteMeal(Long id) {
        Meal meal = findById(id);
        mealRepository.delete(meal);
    }

    // ── Customer operations ───────────────────────────────────────

    public PagedResponse<MealResponse> getAllAvailableMeals(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<MealResponse> result = mealRepository.findByAvailableTrue(pageable)
                .map(MealResponse::from);
        return PagedResponse.from(result);
    }

    public PagedResponse<MealResponse> getMealsByCategory(MealCategory category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<MealResponse> result = mealRepository.findByCategoryAndAvailableTrue(category, pageable)
                .map(MealResponse::from);
        return PagedResponse.from(result);
    }

    public PagedResponse<MealResponse> filterMeals(
            Integer minCalories, Integer maxCalories,
            Integer minProtein, MealCategory category,
            int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("calories").ascending());
        Page<MealResponse> result = mealRepository
                .findByFilters(minCalories, maxCalories, minProtein, category, pageable)
                .map(MealResponse::from);
        return PagedResponse.from(result);
    }

    public PagedResponse<MealResponse> searchMeals(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<MealResponse> result = mealRepository.searchByName(keyword, pageable)
                .map(MealResponse::from);
        return PagedResponse.from(result);
    }

    public MealResponse getMealById(Long id) {
        return MealResponse.from(findById(id));
    }

    // ── Internal ──────────────────────────────────────────────────

    private Meal findById(Long id) {
        return mealRepository.findById(id)
                .orElseThrow(() -> new MealNotFoundException("Meal not found with id: " + id));
    }
}
