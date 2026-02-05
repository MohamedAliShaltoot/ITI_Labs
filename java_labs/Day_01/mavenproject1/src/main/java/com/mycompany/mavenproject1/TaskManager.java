/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mohamed_Ali
 */

public class TaskManager {

    private List<Task> tasks;

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(String nameTask, int id, boolean isActive) {
        Task task = new Task(nameTask, id, isActive);
        tasks.add(task);
    }

    public void removeTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
    }

    public int getNumberActive() {
        int count = 0;
        for (Task t : tasks) {
            if (t.isActive()) count++;
        }
        return count;
    }

    public void removeAllTasks() {
        tasks.clear();
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
}
