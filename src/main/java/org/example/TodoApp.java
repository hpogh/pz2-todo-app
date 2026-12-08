package org.example;

import java.util.List;
import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) {
        TodoList todoList = new TodoList();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Simple Todo CLI.");
        System.out.println("Commands: add <task>, remove <index>, done <index>, search <text>, list, clear, exit");

        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split(" ", 2);
            String command = parts[0].toLowerCase();

            switch (command) {
                case "add":
                    if (parts.length > 1) {
                        todoList.add(parts[1]);
                        System.out.println("Added.");
                    } else {
                        System.out.println("Usage: add <task>");
                    }
                    break;
                case "remove":
                    if (parts.length > 1) {
                        try {
                            int index = Integer.parseInt(parts[1]);
                            if (todoList.remove(index)) {
                                System.out.println("Removed.");
                            } else {
                                System.out.println("Index out of range.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid index.");
                        }
                    } else {
                        System.out.println("Usage: remove <index>");
                    }
                    break;
                case "done":
                    if (parts.length > 1) {
                        try {
                            int index = Integer.parseInt(parts[1]);
                            if (todoList.markDone(index)) {
                                System.out.println("Marked as done.");
                            } else {
                                System.out.println("Index out of range.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid index.");
                        }
                    } else {
                        System.out.println("Usage: done <index>");
                    }
                    break;
                case "search":
                    if (parts.length > 1) {
                        List<TodoItem> found = todoList.search(parts[1]);
                        if (found.isEmpty()) {
                            System.out.println("Nothing found.");
                        } else {
                            for (TodoItem item : found) {
                                System.out.println(item);
                            }
                        }
                    } else {
                        System.out.println("Usage: search <text>");
                    }
                    break;
                case "list":
                    printItems(todoList);
                    break;
                case "clear":
                    todoList.clear();
                    System.out.println("All tasks cleared.");
                    break;
                case "exit":
                    System.out.println("Bye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Unknown command. Commands: add, remove, done, search, list, clear, exit");
                    break;
            }
        }

        scanner.close();
    }

    private static void printItems(TodoList todoList) {
        List<TodoItem> items = todoList.getItems();
        if (items.isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%d: %s%n", i, items.get(i));
        }
    }
}
