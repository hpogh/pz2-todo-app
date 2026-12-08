package org.example;

import java.util.ArrayList;
import java.util.List;

public class TodoList {
    private final List<TodoItem> items = new ArrayList<>();

    public void add(String item) {
        if (item == null) {
            return;
        }
        String trimmedItem = item.trim();
        if (!trimmedItem.isEmpty()) {
            items.add(new TodoItem(trimmedItem));
        }
    }

    public boolean remove(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            return true;
        }
        return false;
    }

    /**
     * Отмечает задачу выполненной.
     *
     * @return true, если индекс существует; иначе false.
     */
    public boolean markDone(int index) {
        if (index >= 0 && index < items.size()) {
            items.get(index).markCompleted();
            return true;
        }
        return false;
    }

    /**
     * Очищает список задач.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Возвращает тексты всех задач (копию, чтобы нельзя было изменить внутренний список).
     */
    public List<String> getAll() {
        List<String> result = new ArrayList<>();
        for (TodoItem item : items) {
            result.add(item.getText());
        }
        return result;
    }

    /**
     * Возвращает копию списка задач вместе со статусом выполнения.
     */
    public List<TodoItem> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Ищет задачи по подстроке без учёта регистра.
     */
    public List<TodoItem> search(String query) {
        List<TodoItem> result = new ArrayList<>();
        if (query == null) {
            return result;
        }
        String normalizedQuery = query.trim().toLowerCase();
        if (normalizedQuery.isEmpty()) {
            return result;
        }
        for (TodoItem item : items) {
            if (item.getText().toLowerCase().contains(normalizedQuery)) {
                result.add(item);
            }
        }
        return result;
    }

    public int size() {
        return items.size();
    }
}
