package org.pet.bookms.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.pet.bookms.database.entity.User;
import org.pet.bookms.database.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    public void deleteUserById(Long userId, Long adminId) {
        if (userId.equals(adminId)) {
            throw new IllegalStateException("Admin cannot delete himself");
        }

        if (!userRepository.existsById(userId)) {
            throw new EntityNotFoundException("User not found");
        }

        userRepository.deleteById(userId);
    }

    public void deleteOwnAccount(Long userId) {
        userRepository.deleteById(userId);
    }

    public void blockUser(Long userId, Long adminId) {
        if (userId.equals(adminId)) {
            throw new IllegalStateException("Admin cannot block himself");
        }

        User user = getUserById(userId);
        user.setEnabled(false);
        userRepository.save(user);
    }

    public void unblockUser(Long id) {
        User user = getUserById(id);
        user.setEnabled(true);
        userRepository.save(user);
    }
}
