package com.smartattendance.core.service;

import com.smartattendance.core.entity.ClassModule;
import com.smartattendance.core.repository.ClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassService {

    @Autowired
    private ClassRepository classRepository;

    public List<ClassModule> getAllClasses() {
        return classRepository.findAll();
    }

    public ClassModule saveClass(ClassModule classModule) {
        return classRepository.save(classModule);
    }

    public void deleteClass(Long id) {
        classRepository.deleteById(id);
    }
}
