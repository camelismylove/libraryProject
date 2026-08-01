package info.camelismylove.libraryProject.config;

import info.camelismylove.libraryProject.models.MyUser;
import info.camelismylove.libraryProject.repository.MyUserRepositoryInterface;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner createInitialUser(
            MyUserRepositoryInterface userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {

                MyUser admin = MyUser.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin123"))
                        .authority("ADMIN")
                        .build();

                userRepository.save(admin);
            }
        };
    }
}
