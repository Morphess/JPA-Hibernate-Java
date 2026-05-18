package org.example.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.entity.Student;

import java.util.List;

public class StudentDao implements GenericDao<Student, Long> {

    private static final EntityManagerFactory ENTITY_MANAGER_FACTORY =
            Persistence.createEntityManagerFactory("hillel-persistence-unit");

    @Override
    public void save(Student entity) {
        if (entity == null) {
            return;
        }

        EntityManager entityManager = ENTITY_MANAGER_FACTORY.createEntityManager();

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(entity);
            entityManager.getTransaction().commit();
        } catch (RuntimeException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw e;
        } finally {
            entityManager.close();
        }
    }

    @Override
    public Student findById(Long id) {
        if (id == null) {
            return null;
        }

        EntityManager entityManager = ENTITY_MANAGER_FACTORY.createEntityManager();

        try {
            return entityManager.find(Student.class, id);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public Student findByEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }

        EntityManager entityManager = ENTITY_MANAGER_FACTORY.createEntityManager();

        try {
            List<Student> students = entityManager
                    .createQuery("SELECT s FROM Student s WHERE s.email = :email", Student.class)
                    .setParameter("email", email)
                    .getResultList();

            return students.isEmpty() ? null : students.get(0);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public List<Student> findAll() {
        EntityManager entityManager = ENTITY_MANAGER_FACTORY.createEntityManager();

        try {
            return entityManager
                    .createQuery("SELECT s FROM Student s", Student.class)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }

    @Override
    public Student update(Student entity) {
        if (entity == null) {
            return null;
        }

        EntityManager entityManager = ENTITY_MANAGER_FACTORY.createEntityManager();

        try {
            entityManager.getTransaction().begin();
            Student updatedStudent = entityManager.merge(entity);
            entityManager.getTransaction().commit();
            return updatedStudent;
        } catch (RuntimeException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw e;
        } finally {
            entityManager.close();
        }
    }

    @Override
    public boolean deleteById(Long id) {
        if (id == null) {
            return false;
        }

        EntityManager entityManager = ENTITY_MANAGER_FACTORY.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            Student student = entityManager.find(Student.class, id);

            if (student == null) {
                entityManager.getTransaction().rollback();
                return false;
            }

            entityManager.remove(student);
            entityManager.getTransaction().commit();
            return true;
        } catch (RuntimeException e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw e;
        } finally {
            entityManager.close();
        }
    }
}