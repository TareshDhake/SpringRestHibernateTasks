package com.tasks.dao;

import com.tasks.model.Task;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskDao {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Task> getAllTasks() {
        return sessionFactory.getCurrentSession().createQuery("from Task", Task.class).list();
    }

    public void saveTask(Task task) {
        sessionFactory.getCurrentSession().save(task);
    }

    public void deleteTask(int id) {
        Task task = sessionFactory.getCurrentSession().get(Task.class, id);
        if(task != null) {
            sessionFactory.getCurrentSession().delete(task);
        }
    }
}
