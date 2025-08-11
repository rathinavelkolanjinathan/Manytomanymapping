package com.test.service;

import com.test.entity.Course;
import jakarta.persistence.EntityManager;


import javax.persistence.EntityTransaction;
import java.util.List;

public class CourseService {
    private EntityManager entityManager;

    public CourseService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public List<Course> getAllCourses() {
        return entityManager.createQuery("SELECT c FROM Course c", Course.class).getResultList();
    }


    public Course saveCourse(Course course) {
        EntityTransaction transaction = (EntityTransaction) entityManager.getTransaction();
        transaction.begin();
        entityManager.persist(course);
        transaction.commit();
        return course;
    }

    public Course getCourseById(Long id) {
        return entityManager.find(Course.class, id);
    }
}
