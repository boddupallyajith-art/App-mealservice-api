package com.fitmeals.mealservice.repository;

import com.fitmeals.mealservice.entity.Meal;
import com.fitmeals.mealservice.entity.MealCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MealRepository extends JpaRepository<Meal, Long> {

    Page<Meal> findByAvailableTrue(Pageable pageable);

    Page<Meal> findByCategoryAndAvailableTrue(MealCategory category, Pageable pageable);

    @Query("SELECT m FROM Meal m WHERE m.available = true " +
           "AND (:minCalories IS NULL OR m.calories >= :minCalories) " +
           "AND (:maxCalories IS NULL OR m.calories <= :maxCalories) " +
           "AND (:minProtein IS NULL OR m.proteinGrams >= :minProtein) " +
           "AND (:category IS NULL OR m.category = :category)")
    Page<Meal> findByFilters(
            @Param("minCalories") Integer minCalories,
            @Param("maxCalories") Integer maxCalories,
            @Param("minProtein") Integer minProtein,
            @Param("category") MealCategory category,
            Pageable pageable
    );

    @Query("SELECT m FROM Meal m WHERE m.available = true AND " +
           "LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Meal> searchByName(@Param("keyword") String keyword, Pageable pageable);
}
