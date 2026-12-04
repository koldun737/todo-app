package org.example;

import java.util.ArrayList;
import java.util.List;

public class TodoApp {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String description) {
        tasks.add(new Task(nextId++, description));
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public boolean completeTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setCompleted(true);
                return true;
            }
        }
        return false;
    }
}