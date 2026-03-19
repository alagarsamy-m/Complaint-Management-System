package com.examly.service;

import com.examly.entity.Department;
import java.util.List;

public interface DepartmentDAO {
    boolean addDepartment(Department department);
    List<Department> getAllDepartments();
    Department getDepartmentById(int departmentId);
}
