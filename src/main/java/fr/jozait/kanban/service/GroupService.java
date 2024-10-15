/* (C)2024 */
package fr.jozait.kanban.service;

import fr.jozait.kanban.domain.Group;
import fr.jozait.kanban.repository.GroupRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GroupService {

  private final GroupRepository groupRepository;

  public GroupService(GroupRepository groupRepository) {
    this.groupRepository = groupRepository;
  }

  public List<Group> findAllGroups() {
    return this.groupRepository.findAll();
  }
}
