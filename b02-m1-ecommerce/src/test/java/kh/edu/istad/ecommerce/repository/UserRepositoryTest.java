package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;

    // Start writing UnitTest
    @Test
    void testFindByFullNameStartsWith() {
        String search = "c";
        List<User> users = userRepository.findByFullNameStartsWithIgnoreCase(search);
        users.forEach(user -> {
            IO.println("Found user: " + user.getFullName());
            IO.println("---------------------------------");
        });
    }

    @Test
    void testFindByFullNameContains() {
        String search = "r";
        List<User> users = userRepository.findByFullNameContainsIgnoreCase(search);
        users.forEach(user -> {
            IO.println("Found user: " + user.getFullName());
            IO.println("---------------------------------");
        });
    }
}
