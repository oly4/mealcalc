package com.example.nutritiontracker.model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * REQUIREMENT: Abstract Data Type (ADT) 1.
 * This ADT is IMMUTABLE.
 *
 * Represents a single meal with its nutritional values.
 *
 * Justification for Immutability:
 * A meal entry, once logged, represents a historical fact. Making the Meal object
 * immutable ensures that its data cannot be accidentally changed after creation.
 * If a user needs to "edit" a meal, the controller will create a new Meal object
 * and replace the old one in the MealLog, preserving data integrity.
 */
public final class Meal implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String name;
    private final double protein;
    private final double carbs;
    private final double fat;
    private final double calories;
    private LocalDate consumedOn;

    /**
     * Constructs a new Meal.
     * @param name The name of the meal/food item.
     * @param protein Grams of protein.
     * @param carbs Grams of carbohydrates.
     * @param fat Grams of fat.
     * @param calories Total calories.
     * @requires name is not null or empty, all nutritional values >= 0.
     * @effects Initializes an immutable Meal object with a unique ID.
     */
    public Meal(String name, double protein, double carbs, double fat, double calories) {
        this(name, protein, carbs, fat, calories, LocalDate.now());
    }

    /**
     * Constructs a new Meal for a specific consumption date.
     * @param name The name of the meal/food item.
     * @param protein Grams of protein.
     * @param carbs Grams of carbohydrates.
     * @param fat Grams of fat.
     * @param calories Total calories.
     * @param consumedOn Date the meal was consumed.
     * @requires name is not null or empty, all nutritional values >= 0, consumedOn != null.
     * @effects Initializes an immutable Meal object with a unique ID and fixed consumption date.
     */
    public Meal(String name, double protein, double carbs, double fat, double calories, LocalDate consumedOn) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.calories = calories;
        this.consumedOn = consumedOn;
        checkRep();
    }

    // Getter methods
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getProtein() {
        return protein;
    }

    public double getCarbs() {
        return carbs;
    }

    public double getFat() {
        return fat;
    }

    public double getCalories() {
        return calories;
    }

    public LocalDate getConsumedOn() {
        return consumedOn;
    }

    /**
     * Adjusts this meal for a different portion size while keeping the original immutable.
     * @param portionMultiplier Portion multiplier (> 0).
     * @return A new Meal instance whose nutrients are scaled by the provided multiplier.
     */
    public Meal scaleBy(double portionMultiplier) {
        if (portionMultiplier <= 0) {
            throw new IllegalArgumentException("Portion multiplier must be positive.");
        }
        if (Double.compare(portionMultiplier, 1.0) == 0) {
            return this;
        }
        return new Meal(
            name,
            protein * portionMultiplier,
            carbs * portionMultiplier,
            fat * portionMultiplier,
            calories * portionMultiplier,
            consumedOn
        );
    }

    @Override
    public String toString() {
        return String.format("%s (P:%.1f, C:%.1f, F:%.1f, Cal:%.1f)", name, protein, carbs, fat, calories);
    }

    /**
     * REQUIREMENT: Equality Implementation.
     *
     * Justification for Equality:
     * Implementing equals() and hashCode() based on the unique ID is essential for the
     * MealLog to function correctly. It allows us to reliably find, select, and
     * delete specific meal entries from the log.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Meal meal = (Meal) o;
        return Objects.equals(id, meal.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    private void checkRep() {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Meal name cannot be empty.");
        }
        if (protein < 0 || carbs < 0 || fat < 0 || calories < 0) {
            throw new IllegalArgumentException("Nutritional values must be non-negative.");
        }
        if (consumedOn == null) {
            throw new IllegalArgumentException("Consumption date must be provided.");
        }
    }

    private void readObject(ObjectInputStream inputStream) throws IOException, ClassNotFoundException {
        inputStream.defaultReadObject();
        if (consumedOn == null) {
            consumedOn = LocalDate.now();
        }
        checkRep();
    }
}
