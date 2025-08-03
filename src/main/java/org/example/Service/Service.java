package org.example.Service;

import lombok.AllArgsConstructor;
import org.example.Entity.Status;
import org.example.Entity.TODO;
import org.example.Repository.Repository;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
public class Service {
    private static Integer idCounterTask = 0;
    private final Repository repository;

    public void addTask(String name, String description, LocalDate dueDate) {
        TODO task = new TODO(++idCounterTask, name, description, Status.TODO, dueDate);
        repository.createTask(task);
    }

    public void editName(Integer id, String name) {
        TODO task = repository.getTask(id);
        if (name != null && !name.isEmpty()) {
            task.setName(name);
            repository.updateTask(task);
        } else {
            throw new IllegalArgumentException("Имя не должно быть пустым");
        }
    }

    public void editDescription(Integer id, String description) {
        if (description != null && !description.isEmpty()) {
            TODO task = repository.getTask(id);
            task.setDescription(description);
            repository.updateTask(task);
        } else {
            throw new IllegalArgumentException("Описание не должно быть пустым");
        }
    }

    public void editDueDate(Integer id, LocalDate dueDate) {
        TODO task = repository.getTask(id);
        if (dueDate != null) {
            task.setDueDate(dueDate);
            repository.updateTask(task);
        } else {
            throw new IllegalArgumentException("Срок не может быть null");
        }
    }

    public void editStatus(Integer id, Status status) {
        TODO task = repository.getTask(id);
        if (status != null) {
            task.setStatus(status);
            repository.updateTask(task);
        } else {
            throw new IllegalArgumentException("Статус не может быть null");
        }
    }

    public void filterStatus(Status status) {
        System.out.println(repository.readAllTasks().stream().filter(task->task.getStatus()==status)
                .collect(Collectors.toList()));
    }

    public void sortByStatus() {
        List<TODO> sortList = repository.readAllTasks().stream()
                .sorted(Comparator.comparingInt(task -> task.getStatus().ordinal()))
                .collect(Collectors.toList());
        for (TODO task : sortList) {
            System.out.println(task);
        }
    }

    public void sortByDueDate() {
        List<TODO> sortList = repository.readAllTasks().stream()
                .sorted(Comparator.comparing(TODO::getDueDate))
                .collect(Collectors.toList());
        for (TODO task : sortList) {
            System.out.println(task);
        }
    }

    public void showListOfTask() {
        repository.readAllTasks();
    }

    public Integer getIdCounterTask() {
        return idCounterTask;
    }
    public void deleteTask(Integer id) {
        repository.deleteTaskFromMap(id);
    }
}
