package com.example.nutritiontracker.controller;

import com.example.nutritiontracker.model.AppModel;
import com.example.nutritiontracker.model.Meal;
import com.example.nutritiontracker.view.MainView;

/**
 * REQUIREMENT: The Controller in MVC.
 *
 * Connects the View and Model. It handles user actions from the view, validates input,
 * and calls the appropriate methods on the model to update the application state.
 */
public class AppController {

    private final AppModel model;
    private final MainView view;

    public AppController(AppModel model, MainView view) {
        this.model = model;
        this.view = view;
    }

    public void updateProfile() {
        try {
            model.updateUserProfile(view.getProfileInput());
        } catch (NumberFormatException e) {
            view.showError("Invalid number format in profile fields. Please enter valid numbers.");
        }
    }

    public void addMeal() {
        String[] inputs = view.getMealInput();
        String name = inputs[0];

        if (name == null || name.trim().isEmpty()) {
            view.showError("Meal name cannot be empty.");
            return;
        }

        try {
            double protein = Double.parseDouble(inputs[1]);
            double carbs = Double.parseDouble(inputs[2]);
            double fat = Double.parseDouble(inputs[3]);
            double calories = Double.parseDouble(inputs[4]);

            // Basic validation for non-negative numbers
            if (protein < 0 || carbs < 0 || fat < 0 || calories < 0) {
                view.showError("Nutritional values cannot be negative.");
                return;
            }

            Meal meal = new Meal(
                name,
                protein,
                carbs,
                fat,
                calories,
                model.getMealLog().getLogDate()
            );
            model.addMeal(meal);
            view.clearMealInput();
        } catch (NumberFormatException e) {
            view.showError("Invalid number format in meal fields. Please enter valid numbers.");
        }
    }

    public void removeMeal() {
        Meal selected = view.getSelectedMeal();
        if (selected != null) {
            model.removeMeal(selected.getId());
        } else {
            view.showError("Please select a meal to remove.");
        }
    }
}
