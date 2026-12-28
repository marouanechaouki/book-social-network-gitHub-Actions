package fr.cnam.booknetwork.repositories;

import fr.cnam.booknetwork.user.User;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;

import java.util.Optional;

public interface UserRepository extends JpaRepositoryImplementation<User, Integer> {
    Optional<User> findByEmail(String email);
}
