package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public StudentService() {
        // seed with a sample student
        Student s = new Student(idCounter.getAndIncrement(), "Alice Example", 20, "alice@example.com");
        store.put(s.getId(), s);
    }

    public Collection<Student> listAll() {
        return new ArrayList<>(store.values());
    }

    public Student getById(Long id) {
        return store.get(id);
    }

    public Student create(Student s) {
        long id = idCounter.getAndIncrement();
        s.setId(id);
        store.put(id, s);
        return s;
    }

    public Student update(Long id, Student s) {
        Student existing = store.get(id);
        if (existing == null) return null;
        // simple replace of fields
        existing.setName(s.getName());
        existing.setAge(s.getAge());
        existing.setEmail(s.getEmail());
        return existing;
    }

    public boolean delete(Long id) {
        return store.remove(id) != null;
    }
}
