package library;

import java.util.ArrayList;
import java.util.List;
import observer.Observer;

public class Book {
    private String title;
    private boolean isAvailable;
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void notifyUsers() {
        for (Observer o : observers) {
            o.update(title + " is now available!");
        }
    }

    public void returnBook() {
        isAvailable = true;
        System.out.println(title + " returned.");
        notifyUsers(); 
    }

    public Book(String title) {
        this.title = title;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getTitle() {
        return title;
    }

    public void borrowBook(User user) {
        if (isAvailable) {
            isAvailable = false;
            System.out.println(user.getName() + " " + title + " has been borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

  
}
