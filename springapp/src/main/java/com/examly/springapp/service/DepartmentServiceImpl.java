package com.examly.springapp.service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl {

    private final DepartmentRepository repository;

    public DepartmentServiceImpl(DepartmentRepository repository) {
        this.repository = repository;
    }

    public List<Department> getAll() {
        return repository.findAll();
    }

    public Department getById(long id) {
        return repository.findById(id).orElse(null);
    }
    
    public Department create(Department department) {
        return repository.save(department);
    }
    
    public Department update(long id, Department department) {
        if (repository.existsById(id)) {
            department.setDepartmentId(id);
            return repository.save(department);
        }
        return null;
    }
    
    public void delete(long id) {
        repository.deleteById(id);
    }
    
    public Page<Department> getAllPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }
}