package com.example.nutritiontracker.model;

public interface Observer {
    void update(AppModel model);
}

interface Observable {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}
