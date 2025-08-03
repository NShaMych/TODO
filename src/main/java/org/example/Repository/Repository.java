package org.example.Repository;

import org.example.Entity.TODO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Repository {
    private Map<Integer, TODO> tasks = new HashMap<>();

    public boolean createTask(TODO task) {
        if (tasks.containsValue(task.getName())) {
            System.out.println("Задача " + task.getName() + " уже существует");
            return false;
        } else {
            tasks.put(task.getId(), task);
            return true;
        }
    }

    public boolean deleteTaskFromMap(Integer id) {
        if (tasks.containsKey(id)) {
            tasks.remove(id);
            System.out.println("Задача с ID: " + id + " удалена");
            return true;
        } else {
            System.out.println("Задачи с ID: " + id + " не существует");
            return false;
        }
    }

    public List<TODO> readAllTasks() {
        List<TODO> list = tasks.values().stream().collect(Collectors.toList());
        if (list.isEmpty()) {
            System.out.println("Cписок задач пуст");
        } else {
            for (TODO task : list) {
                System.out.println(task);
            }
        }
        return list;
    }

    public boolean updateTask(TODO task) {
        if (!tasks.containsKey(task.getId())) {
            System.out.println("Задачи с ID: " + task.getId() + " не существует");
            return false;
        } else {
            tasks.put(task.getId(), task);
            return true;
        }
    }
    public TODO getTask (Integer id) {
        return tasks.get(id);
    }
}
