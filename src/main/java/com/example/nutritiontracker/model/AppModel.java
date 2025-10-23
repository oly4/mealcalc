package com.example.nutritiontracker.model;

import com.example.nutritiontracker.model.RequirementCalculator.DailyRequirements;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * REQUIREMENT: Observer Pattern (The Observable/Subject).
 *
 * This class acts as a central hub for the application's model state. It holds
 * the UserProfile and the MealLog. It implements the Observable interface to notify
 * the View whenever any part of the model's state changes.
 */
public class AppModel implements Observable, Serializable {
    private static final long serialVersionUID = 1L;

    private UserProfile userProfile;
    private MealLog mealLog;
    private transient List<Observer> observers; // transient: don't save observers
    private transient RequirementCalculator requirementCalculator;

    public AppModel() {
        this.userProfile = new UserProfile();
        this.mealLog = new MealLog();
        ensureTransientState();
    }

    // --- Business Logic Methods that modify state ---

    public void updateUserProfile(UserProfile profile) {
        ensureTransientState();
        this.userProfile = profile;
        notifyObservers();
    }

    public void addMeal(Meal meal) {
        ensureTransientState();
        this.mealLog.addMeal(meal);
        notifyObservers();
    }

    public void removeMeal(String mealId) {
        ensureTransientState();
        this.mealLog.removeMeal(mealId);
        notifyObservers();
    }

    // --- Getters for state information ---
    public UserProfile getUserProfile() {
        return userProfile;
    }

    public MealLog getMealLog() {
        return mealLog;
    }

    public DailyRequirements getDailyRequirements() {
        ensureTransientState();
        return requirementCalculator.calculate(userProfile);
    }

    // --- Observer Pattern Implementation ---
    @Override
    public void addObserver(Observer observer) {
        ensureTransientState();
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        ensureTransientState();
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        ensureTransientState();
        for (Observer observer : observers) {
            observer.update(this);
        }
    }

    private void ensureTransientState() {
        if (observers == null) {
            observers = new ArrayList<>();
        }
        if (requirementCalculator == null) {
            requirementCalculator = new RequirementCalculator();
        }
    }

    private void readObject(ObjectInputStream inputStream) throws IOException, ClassNotFoundException {
        inputStream.defaultReadObject();
        ensureTransientState();
    }
}
