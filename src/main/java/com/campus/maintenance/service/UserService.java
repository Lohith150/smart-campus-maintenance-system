package com.campus.maintenance.service;

import com.campus.maintenance.model.User;
import com.campus.maintenance.model.Department;
import com.campus.maintenance.repository.UserRepository;
import com.campus.maintenance.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public UserService(UserRepository userRepository, DepartmentRepository departmentRepository) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
    }

    public User addUser(User user) {
        if (user.getDepartment() != null) {
            Long id = user.getDepartment().getDepartmentId();
            Department department = departmentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            user.setDepartment(department);
        }
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    public User updateUser(Long id, User updated) {
        User user = getUserById(id);
        user.setFullName(updated.getFullName());
        user.setEmail(updated.getEmail());
        user.setPassword(updated.getPassword());
        user.setRole(updated.getRole());

        if (updated.getDepartment() != null) {
            Long departmentId = updated.getDepartment().getDepartmentId();
            Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            user.setDepartment(department);
        }
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.delete(getUserById(id));
    }

    public List<User> getUsersByRole(String role) {
        return userRepository.findByRole(role);
    }

    public List<User> getUsersByDepartment(Long departmentId) {
        return userRepository.findByDepartmentDepartmentId(departmentId);
    }
}
