package com.nishan.service.implementation;

import com.nishan.exception.UserException;
import com.nishan.model.User;
import com.nishan.repository.UserRepository;
import com.nishan.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {
    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) throws UserException {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent())
            return user.get();
        throw new UserException("User not present");
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id) throws Exception {
        Optional<User> opt = userRepository.findById(id);
        if (opt.isEmpty()) {
            throw new Exception("User not found with id : " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public User updateUser(Long id, User user) throws UserException {
        Optional<User> opt = userRepository.findById(id);
        if (opt.isEmpty()) {
            throw new UserException("User not found with id : " + id);
        }

        User existingUser = opt.get();
        existingUser.setFullName(user.getFullName());
        existingUser.setPhone(user.getPhone());
        existingUser.setRole(user.getRole());

        return userRepository.save(existingUser);
    }
}
