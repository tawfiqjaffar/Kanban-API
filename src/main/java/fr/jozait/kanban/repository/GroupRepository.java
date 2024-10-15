/* (C)2024 */
package fr.jozait.kanban.repository;

import fr.jozait.kanban.domain.Group;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GroupRepository extends JpaRepository<Group, String> {

  Optional<Group> findByName(String name);

  boolean existsByName(String name);
}
