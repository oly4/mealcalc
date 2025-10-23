package com.example.nutritiontracker.model;

/**
 * Encapsulates the nutrition requirement calculations so they can be reused or
 * replaced without touching the rest of the model layer.
 */
public final class RequirementCalculator {

    public DailyRequirements calculate(UserProfile profile) {
        if (profile == null) {
            throw new IllegalArgumentException("User profile is required for calculations.");
        }

        // Using Mifflin-St Jeor formula for BMR (assuming male baseline).
        double bmr = 10 * profile.getWeightKg()
            + 6.25 * profile.getHeightCm()
            - 5 * profile.getAge()
            + 5;

        double maintenanceCalories = bmr * profile.getActivityLevel().multiplier;
        double targetCalories = maintenanceCalories + profile.getGoal().calorieModifier;

        // Macronutrient split (40% carbs, 30% protein, 30% fat)
        double protein = (targetCalories * 0.30) / 4;
        double carbs = (targetCalories * 0.40) / 4;
        double fat = (targetCalories * 0.30) / 9;

        return new DailyRequirements(targetCalories, protein, carbs, fat);
    }

    public record DailyRequirements(double calories, double protein, double carbs, double fat) { }
}
