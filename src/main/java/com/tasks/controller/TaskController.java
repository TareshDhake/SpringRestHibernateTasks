package com.tasks.controller;

import com.tasks.dao.TaskDao;
import com.tasks.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Transactional
public class TaskController {

    @Autowired
    private TaskDao taskDao;

    @GetMapping
    public List<Task> getTasks() {
        return taskDao.getAllTasks();
    }

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        taskDao.saveTask(task);
        return task;
    }

    @DeleteMapping
    public void deleteTask(@PathVariable int id) {
        taskDao.deleteTask(id);
    }
}
