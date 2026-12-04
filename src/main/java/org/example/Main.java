package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TodoApp app = new TodoApp();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в Todo App!");

        while (true) {
            System.out.println("\n1. Добавить задачу\n2. Показать задачи\n3. Выполнить задачу\n0. Выход");
            System.out.print("Выберите действие: ");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Введите описание задачи: ");
                app.addTask(scanner.nextLine());
                System.out.println("Задача добавлена!");
            } else if (choice.equals("2")) {
                if (app.getTasks().isEmpty()) {
                    System.out.println("Список задач пуст.");
                } else {
                    for (Task t : app.getTasks()) {
                        System.out.println(t.getId() + ". [" + (t.isCompleted() ? "x" : " ") + "] " + t.getDescription());
                    }
                }
            } else if (choice.equals("3")) {
                System.out.print("Введите ID задачи для выполнения: ");
                int id = Integer.parseInt(scanner.nextLine());
                if (app.completeTask(id)) {
                    System.out.println("Задача выполнена!");
                } else {
                    System.out.println("Задача не найдена.");
                }
            } else if (choice.equals("0")) {
                System.out.println("Выход...");
                break;
            } else {
                System.out.println("Неверный ввод.");
            }
        }
        scanner.close();
    }
}