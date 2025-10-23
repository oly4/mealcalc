package com.example.nutritiontracker.model;

import java.io.Serializable;

/**
 * A mutable data class to hold user's physical information and goals.
 */
public class UserProfile implements Serializable {
    private static final long serialVersionUID = 1L;

    private double weightKg; // in kilograms
    private double heightCm; // in centimeters
    private int age;
    private ActivityLevel activityLevel;
    private Goal goal;

    public enum ActivityLevel {
        SEDENTARY(1.2),
        LIGHTLY_ACTIVE(1.375),
        MODERATELY_ACTIVE(1.55),
        VERY_ACTIVE(1.725),
        EXTRA_ACTIVE(1.9);

        public final double multiplier;

        ActivityLevel(double multiplier) {
            this.multiplier = multiplier;
        }
    }

    public enum Goal {
        LOSE_WEIGHT(-500),
        MAINTAIN_WEIGHT(0),
        GAIN_WEIGHT(500);

        public final int calorieModifier;

        Goal(int calorieModifier) {
            this.calorieModifier = calorieModifier;
        }
    }

    public UserProfile() {
        // Default values
        this.weightKg = 70;
        this.heightCm = 175;
        this.age = 30;
        this.activityLevel = ActivityLevel.MODERATELY_ACTIVE;
        this.goal = Goal.MAINTAIN_WEIGHT;
    }

    // Getters and Setters
    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public double getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(double heightCm) {
        this.heightCm = heightCm;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public ActivityLevel getActivityLevel() {
        return activityLevel;
    }

    public void setActivityLevel(ActivityLevel activityLevel) {
        this.activityLevel = activityLevel;
    }

    public Goal getGoal() {
        return goal;
    }

    public void setGoal(Goal goal) {
        this.goal = goal;
    }
}
