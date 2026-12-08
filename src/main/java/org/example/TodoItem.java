package org.example;

/**
 * Одна задача списка.
 */
public class TodoItem {
    private final String text;
    private boolean completed;

    public TodoItem(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    @Override
    public String toString() {
        return (completed ? "[x] " : "[ ] ") + text;
    }
}
