package org.ac.cst8277.Almuazzen.Dania.usermanagement.repository;

import org.ac.cst8277.Almuazzen.Dania.usermanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
