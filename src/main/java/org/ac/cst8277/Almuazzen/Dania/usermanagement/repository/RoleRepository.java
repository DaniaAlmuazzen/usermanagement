package org.ac.cst8277.Almuazzen.Dania.usermanagement.repository;

import org.ac.cst8277.Almuazzen.Dania.usermanagement.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface RoleRepository extends JpaRepository<Role, UUID> {
}
