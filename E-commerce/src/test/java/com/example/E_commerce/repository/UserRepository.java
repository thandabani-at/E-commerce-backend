package com.example.E_commerce.repository;

import com.example.E_commerce.entity.Role;
import com.example.E_commerce.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;


    @Test
    void testSaveUser() {

        User user = User.builder()
                .firstName("Thandabani")
                .lastName("K")
                .email("thandabani@gmail.com")
                .password("12345")
                .role(Role.CUSTOMER)
                .build();

        User saved = userRepository.save(user);

        assertNotNull(saved.getId());
        assertEquals("Thandabani", saved.getFirstName());
    }


    @Test
    void testFindByEmail() {

        User user = User.builder()
                .firstName("Admin")
                .lastName("User")
                .email("admin@gmail.com")
                .password("admin123")
                .role(Role.ADMIN)
                .build();

        userRepository.save(user);

        Optional<User> found =
                userRepository.findByEmail("admin@gmail.com");

        assertTrue(found.isPresent());
        assertEquals(Role.ADMIN,
                found.get().getRole());
    }


    @Test
    void testExistsByEmail() {

        User user = User.builder()
                .firstName("Test")
                .lastName("User")
                .email("test@gmail.com")
                .password("pass")
                .role(Role.CUSTOMER)
                .build();

        userRepository.save(user);

        boolean exists =
                userRepository.existsByEmail("test@gmail.com");

        assertTrue(exists);
    }


    @Test
    void testEmailNotFound() {

        Optional<User> found =
                userRepository.findByEmail("notfound@gmail.com");

        assertFalse(found.isPresent());
    }
}