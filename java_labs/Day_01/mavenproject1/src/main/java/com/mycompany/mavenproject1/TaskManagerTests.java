/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Mohamed_Ali
 */
package org.example.tests;

import org.example.TaskManger;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import java.util.stream.Stream;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

import com.chutneytesting.junit.api.BeforeAll;



public class TaskManagerTests {

    private static TaskManager taskManger;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Before all TaskManger test cases");
        taskManger = new TaskManager();
    }

    static Stream<Arguments> provideAddTaskData() {
        return Stream.of(
                Arguments.of("Task1", 1, true, 1),
                Arguments.of("Task2", 2, false, 0),
                Arguments.of("Task3", 3, true, 1)
        );
    }

    @DisplayName("Test- Add Task functionality")
    @ParameterizedTest
    @MethodSource("provideAddTaskData")
    void testAddTask(String name, int id, boolean isActive, int expectedActive) {
        taskManger.removeAllTasks();
        taskManger.addTask(name, id, isActive);
        assertEquals(expectedActive, taskManger.getNumberActive());
    }

    @Test
    @DisplayName("Test- Remove Task by ID")
    void testRemoveTask() {
        taskManger.removeAllTasks();
        taskManger.addTask("Task1", 1, true);
        taskManger.addTask("Task2", 2, true);

        taskManger.removeTask(1);
        assertEquals(1, taskManger.getNumberActive());
    }

    @Test
    @DisplayName("Test- Remove All Tasks")
    @Tag("FEB_RELEASE")
    void testRemoveAllTasks() {
        taskManger.addTask("Task1", 1, true);
        taskManger.addTask("Task2", 2, false);

        taskManger.removeAllTasks();
        assertEquals(0, taskManger.getNumberActive());
    }

    @Test
    @DisplayName("Test- Count Active Tasks")
    void testGetNumberActive() {
        taskManger.removeAllTasks();
        taskManger.addTask("Task1", 1, true);
        taskManger.addTask("Task2", 2, false);
        taskManger.addTask("Task3", 3, true);

        assertEquals(2, taskManger.getNumberActive());
    }

     @Test
    void demoPrint() {
        System.out.println("TEST IS RUNNING");
        assertEquals(1, 1);
    }
}
