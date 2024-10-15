/* (C)2024 */
package fr.jozait.kanban.service;

import fr.jozait.kanban.domain.Group;
import fr.jozait.kanban.exception.KanbanException;
import fr.jozait.kanban.repository.GroupRepository;
import java.util.Collections;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

  private final GroupRepository groupRepository;

  public CustomUserDetailService(GroupRepository groupRepository) {
    this.groupRepository = groupRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Group group =
        groupRepository
            .findByName(username)
            .orElseThrow(() -> KanbanException.AUTHENTICATION_FAILED);

    return new User(group.getName(), group.getPassword(), Collections.emptyList());
  }
}
