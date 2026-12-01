package org.example;

import java.util.List;
import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) {
        TodoList todoList = new TodoList();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Simple Todo CLI. Commands: add <task>, remove <index>, list, exit");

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
                case "list":
                    List<String> items = todoList.getAll();
                    if (items.isEmpty()) {
                        System.out.println("(empty)");
                    } else {
                        for (int i = 0; i < items.size(); i++) {
                            System.out.printf("%d: %s%n", i, items.get(i));
                        }
                    }
                    break;
                case "exit":
                    System.out.println("Bye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Unknown command. Commands: add <task>, remove <index>, list, exit");
                    break;
            }
        }

        scanner.close();
    }
}
