package kh.edu.istad.ecommerce.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.ecommerce.model.User;
import kh.edu.istad.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitialization {

    private final UserRepository userRepository;

    @PostConstruct
    void init() {
        if (userRepository.count() == 0) {
            // insert user into table m1_users
            // 1. Create entity object
            User user = new User();
            user.setFullName("Administrator");
            user.setUsername("admin");
            user.setPassword("qwer");
            user.setIsActive(true);

            User user2 = new User();
            user2.setFullName("Editor");
            user2.setUsername("editor");
            user2.setPassword("qwer");
            user2.setIsActive(true);

            User user3 = new User();
            user3.setFullName("Chan Chhaya");
            user3.setUsername("chanchhaya");
            user3.setPassword("qwer");
            user3.setIsActive(false);

            // 2. Invoke repository method
            userRepository.save(user);
            userRepository.save(user2);
            userRepository.save(user3);
        }
    }

}
