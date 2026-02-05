package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.codegnan.model.User;
import com.codegnan.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;

    // constructor injection
    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    // =========================
    // REGISTER
    // =========================
    @Override
    public User register(User user) {

        // check email already exists
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        return repo.save(user);
    }

    // =========================
    // LOGIN
    // =========================
    @Override
    public User login(String email, String password) {

        Optional<User> optional = repo.findByEmail(email);

        if (optional.isPresent()) {

            User dbUser = optional.get();

            if (dbUser.getPassword().equals(password)) {
                return dbUser;
            }
        }

        throw new RuntimeException("Invalid email or password");
    }

    // =========================
    // GET ALL USERS
    // =========================
    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // =========================
    // GET BY ID
    // =========================
    @Override
    public User getById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // =========================
    // UPDATE
    // =========================
    @Override
    public User updateUser(Integer id, User user) {

        User dbUser = getById(id);

        dbUser.setUsername(user.getUsername());
        dbUser.setEmail(user.getEmail());
        dbUser.setPassword(user.getPassword());

        return repo.save(dbUser);
    }

    // =========================
    // DELETE
    // =========================
    @Override
    public void deleteUser(Integer id) {
        repo.deleteById(id);
    }
}
