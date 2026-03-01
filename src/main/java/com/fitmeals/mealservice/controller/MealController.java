package com.fitmeals.mealservice.controller;

import com.fitmeals.mealservice.dto.request.MealRequest;
import com.fitmeals.mealservice.dto.response.MealResponse;
import com.fitmeals.mealservice.dto.response.PagedResponse;
import com.fitmeals.mealservice.entity.MealCategory;
import com.fitmeals.mealservice.service.MealService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/meals")
@RequiredArgsConstructor
@Tag(name = "Meals", description = "Browse and manage meals")
@SecurityRequirement(name = "bearerAuth")
public class MealController {

    private final MealService mealService;

    // ── Customer endpoints ────────────────────────────────────────

    @GetMapping
    @Operation(summary = "Get all available meals (paginated)")
    public ResponseEntity<PagedResponse<MealResponse>> getAllMeals(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(mealService.getAllAvailableMeals(page, size));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a meal by ID")
    public ResponseEntity<MealResponse> getMealById(@PathVariable Long id) {
        return ResponseEntity.ok(mealService.getMealById(id));
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Get meals by category (HIGH_PROTEIN, KETO, VEGAN etc.)")
    public ResponseEntity<PagedResponse<MealResponse>> getMealsByCategory(
            @PathVariable MealCategory category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(mealService.getMealsByCategory(category, page, size));
    }

    @GetMapping("/filter")
    @Operation(summary = "Filter meals by calories, protein and category")
    public ResponseEntity<PagedResponse<MealResponse>> filterMeals(
            @RequestParam(required = false) Integer minCalories,
            @RequestParam(required = false) Integer maxCalories,
            @RequestParam(required = false) Integer minProtein,
            @RequestParam(required = false) MealCategory category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(mealService.filterMeals(minCalories, maxCalories, minProtein, category, page, size));
    }

    @GetMapping("/search")
    @Operation(summary = "Search meals by name")
    public ResponseEntity<PagedResponse<MealResponse>> searchMeals(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(mealService.searchMeals(keyword, page, size));
    }

    // ── Admin endpoints ───────────────────────────────────────────

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('CHEF')")
    @Operation(summary = "Create a new meal [ADMIN/CHEF]")
    public ResponseEntity<MealResponse> createMeal(@Valid @RequestBody MealRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mealService.createMeal(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('CHEF')")
    @Operation(summary = "Update an existing meal [ADMIN/CHEF]")
    public ResponseEntity<MealResponse> updateMeal(
            @PathVariable Long id,
            @Valid @RequestBody MealRequest request
    ) {
        return ResponseEntity.ok(mealService.updateMeal(id, request));
    }

    @PatchMapping("/{id}/toggle-availability")
    @PreAuthorize("hasRole('ADMIN') or hasRole('CHEF')")
    @Operation(summary = "Toggle meal availability on/off [ADMIN/CHEF]")
    public ResponseEntity<MealResponse> toggleAvailability(@PathVariable Long id) {
        return ResponseEntity.ok(mealService.toggleAvailability(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a meal [ADMIN only]")
    public ResponseEntity<Void> deleteMeal(@PathVariable Long id) {
        mealService.deleteMeal(id);
        return ResponseEntity.noContent().build();
    }
}
