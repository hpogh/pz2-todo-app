package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TodoListTest {

    @Test
    void addAndList() {
        TodoList todoList = new TodoList();
        todoList.add("  task1  ");

        assertEquals(1, todoList.size());
        assertEquals("task1", todoList.getAll().get(0));
    }

    @Test
    void remove() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.add("b");

        assertTrue(todoList.remove(0));
        assertEquals(1, todoList.size());
        assertEquals("b", todoList.getAll().get(0));
        assertFalse(todoList.remove(10));
    }

    @Test
    void addEmptyIgnored() {
        TodoList todoList = new TodoList();
        todoList.add("   ");
        todoList.add(null);

        assertEquals(0, todoList.size());
    }

    @Test
    void getAllReturnsCopy() {
        TodoList todoList = new TodoList();
        todoList.add("task");

        List<String> items = todoList.getAll();
        items.add("another");

        assertEquals(1, todoList.size());
    }

    @Test
    void markDoneMarksTaskAndChecksIndex() {
        TodoList todoList = new TodoList();
        todoList.add("task");

        assertTrue(todoList.markDone(0));
        assertTrue(todoList.getItems().get(0).isCompleted());
        assertFalse(todoList.markDone(5));
    }

    @Test
    void clearRemovesAllTasks() {
        TodoList todoList = new TodoList();
        todoList.add("a");
        todoList.add("b");

        todoList.clear();

        assertEquals(0, todoList.size());
        assertTrue(todoList.getAll().isEmpty());
    }

    @Test
    void searchFindsBySubstringIgnoringCase() {
        TodoList todoList = new TodoList();
        todoList.add("Buy milk");
        todoList.add("Read book");

        List<TodoItem> found = todoList.search("MILK");

        assertEquals(1, found.size());
        assertEquals("Buy milk", found.get(0).getText());
    }

    @Test
    void searchReturnsEmptyForUnknownOrBlankQuery() {
        TodoList todoList = new TodoList();
        todoList.add("task");

        assertTrue(todoList.search("xyz").isEmpty());
        assertTrue(todoList.search(null).isEmpty());
        assertTrue(todoList.search("   ").isEmpty());
    }
}
