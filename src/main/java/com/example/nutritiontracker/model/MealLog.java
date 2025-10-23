package com.example.nutritiontracker.model;

import com.example.nutritiontracker.model.RequirementCalculator.DailyRequirements;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * REQUIREMENT: Abstract Data Type (ADT) 2.
 * This ADT is MUTABLE and includes AF, RI, and checkRep().
 *
 * Manages a collection of meals for a single day.
 *
 * Abstraction Function (AF):
 * AF(c) = A user's daily record of meals, represented by the Meal objects in the {@code c.meals} list.
 *
 * Representation Invariant (RI):
 * 1. {@code meals} list is not null.
 * 2. No element in the {@code meals} list is null.
 * 3. All Meal objects within the {@code meals} list are unique (checked by ID).
 * 4. Every Meal in {@code meals} has a {@code consumedOn} value equal to {@code logDate}.
 *
 * Safety from Rep Exposure:
 * The {@link #getMeals()} method returns an unmodifiable list to prevent clients from
 * changing the internal state in a way that could violate the RI.
 */
public class MealLog implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<Meal> meals;
    private LocalDate logDate;

    public MealLog() {
        this(LocalDate.now());
    }

    public MealLog(LocalDate logDate) {
        if (logDate == null) {
            throw new IllegalArgumentException("Log date cannot be null.");
        }
        this.meals = new ArrayList<>();
        this.logDate = logDate;
        checkRep();
    }

    /**
     * Checks that the Representation Invariant holds.
     */
    private void checkRep() {
        if (meals == null) {
            throw new IllegalStateException("RI Violated: meals list cannot be null");
        }
        if (logDate == null) {
            throw new IllegalStateException("RI Violated: log date cannot be null");
        }
        Set<String> ids = new HashSet<>();
        for (Meal meal : meals) {
            if (meal == null) {
                throw new IllegalStateException("RI Violated: meal cannot be null");
            }
            if (!ids.add(meal.getId())) {
                throw new IllegalStateException("RI Violated: duplicate meal ID found: " + meal.getId());
            }
            if (!logDate.equals(meal.getConsumedOn())) {
                throw new IllegalStateException("RI Violated: meal date does not match log date: " + meal.getConsumedOn());
            }
        }
    }

    /**
     * Adds a meal to the log.
     * @param meal The meal to add.
     * @requires meal is not null.
     * @effects Adds the meal to the log.
     */
    public void addMeal(Meal meal) {
        if (meal == null) {
            throw new IllegalArgumentException("Meal cannot be null.");
        }
        if (!logDate.equals(meal.getConsumedOn())) {
            throw new IllegalArgumentException("Meal date does not match log date.");
        }
        this.meals.add(meal);
        checkRep();
    }

    /**
     * Removes a meal from the log.
     * @param mealId The ID of the meal to remove.
     * @requires mealId is not null.
     * @effects Removes the meal with the given ID from the log.
     */
    public void removeMeal(String mealId) {
        if (mealId == null) {
            throw new IllegalArgumentException("Meal ID cannot be null.");
        }
        this.meals.removeIf(meal -> meal.getId().equals(mealId));
        checkRep();
    }

    /**
     * Provides a safe, unmodifiable view of the meals in the log.
     * @return An unmodifiable list of meals.
     */
    public List<Meal> getMeals() {
        return Collections.unmodifiableList(meals);
    }

    public LocalDate getLogDate() {
        return logDate;
    }

    // --- Calculation Methods ---
    public double getTotalCalories() {
        return meals.stream().mapToDouble(Meal::getCalories).sum();
    }

    public double getTotalProtein() {
        return meals.stream().mapToDouble(Meal::getProtein).sum();
    }

    public double getTotalCarbs() {
        return meals.stream().mapToDouble(Meal::getCarbs).sum();
    }

    public double getTotalFat() {
        return meals.stream().mapToDouble(Meal::getFat).sum();
    }

    public double remainingCalories(DailyRequirements requirements) {
        if (requirements == null) {
            throw new IllegalArgumentException("Daily requirements are required.");
        }
        return requirements.calories() - getTotalCalories();
    }

    private void readObject(ObjectInputStream inputStream) throws IOException, ClassNotFoundException {
        inputStream.defaultReadObject();
        if (logDate == null) {
            logDate = LocalDate.now();
        }
        checkRep();
    }
}
