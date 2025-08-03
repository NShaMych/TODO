package org.example.Controller;

import lombok.AllArgsConstructor;
import org.example.Entity.Status;
import org.example.Service.Service;

import java.time.LocalDate;
import java.util.Scanner;

@AllArgsConstructor
public class Controller {
    private final Service service;
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.println("Приложение запущено");
        boolean running = true;
        while (running) {
            printMenu();
            int command = scanner.nextInt();

            switch (command) {
                case 1:
                    add();
                    break;
                case 2:
                    list();
                    break;
                case 3:
                    edit();
                    break;
                case 4:
                    delete();
                    break;
                case 5:
                    filter();
                    break;
                case 6:
                    sort();
                    break;
                case 7:
                    running = false;
                    System.out.println("Выход из приложения");
                    break;
                default:
                    System.out.println("Некорректная команда");

            }

        }
    }

    private void printMenu() {
        System.out.println("Введите комманду");
        System.out.println("1 add    Добавить новую задачу");
        System.out.println("2 list   Показать все задачи");
        System.out.println("3 edit   Редактировать существующую задачу");
        System.out.println("4 delete Удалить задачу");
        System.out.println("5 filter Показать задачи с определённым статусом");
        System.out.println("6 sort   Отсортировать задачи");
        System.out.println("7 exit   Завершить работу приложения");
        System.out.print(">");
    }

    private void add() {
        System.out.println("Name ");
        System.out.print(">");
        String name = scanner.nextLine();
        scanner.nextLine();
        System.out.println("Description ");
        System.out.print(">");
        String description = scanner.nextLine();
        System.out.println("Due date в формате (уууу-mm-dd)");
        System.out.print(">");
        LocalDate dueDate = (LocalDate.parse(scanner.nextLine()));
        service.addTask(name, description, dueDate);
        System.out.println("Задача добавлена. Присвоен ID:" + service.getIdCounterTask());
    }

    private void list() {
        service.showListOfTask();
    }

    private void edit() {
        System.out.println("Выберите критерий для редактирования задачи");
        System.out.println("1 Отредактировать name");
        System.out.println("2 Отредактировать description");
        System.out.println("3 Отредактировать dueDate");
        System.out.println("4 Отредактировать статус");
        System.out.print(">");
        int command = scanner.nextInt();
        switch (command) {
            case 1:
                System.out.println("Введите ID задачи для изменения name");
                System.out.println(">");
                int id_case1 = scanner.nextInt();
                System.out.println("Введите новое name для задачи");
                System.out.println(">");
                String name = scanner.nextLine();
                service.editName(id_case1, name);
                break;
            case 2:
                System.out.println("Введите ID задачи для изменения description");
                System.out.print(">");
                int id_case2 = scanner.nextInt();
                System.out.println("Введите новое description для задачи");
                System.out.print(">");
                String description = scanner.nextLine();
                service.editDescription(id_case2, description);
                break;
            case 3:
                System.out.println("Введите ID задачи для изменения dueDate");
                System.out.print(">");
                int id_case3 = scanner.nextInt();
                System.out.println("Введите новый dueDate в формате (уууу-mm-dd)");
                System.out.print(">");
                LocalDate dueDate = LocalDate.parse(scanner.nextLine());
                service.editDueDate(id_case3, dueDate);
                break;
            case 4:
                System.out.println("Введите ID задачи для изменения Status");
                System.out.print(">");
                int id_case4 = scanner.nextInt();
                System.out.println("Введите новый Status (TODO, IN_PROGRESS, DONE)");
                System.out.print(">");
                Status status = Status.valueOf(scanner.nextLine());
                service.editStatus(id_case4, status);
                break;
            default:
                System.out.println("Некорректная команда");
        }

    }

    private void delete() {
        System.out.println("Введите ID задачи для удаления");
        System.out.print(">");
        int id = scanner.nextInt();
        service.deleteTask(id);
    }

    private void filter() {
        System.out.println("Введите статус для фильтрации");
        System.out.print(">");
        Status status = Status.valueOf(scanner.nextLine());
        service.filterStatus(status);
    }

    private void sort() {
        System.out.println("Выберите критерий для сортировки");
        System.out.println("1 По статусу");
        System.out.println("2 По сроку выполнения");
        System.out.print(">");
        int command = scanner.nextInt();
        switch (command) {
            case 1:
                service.sortByStatus();
                break;
            case 2:
                service.sortByDueDate();
                break;
            default:
                System.out.println("Некорректная команда");
        }
    }
}
