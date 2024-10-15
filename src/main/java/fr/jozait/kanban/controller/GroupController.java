/* (C)2024 */
package fr.jozait.kanban.controller;

import fr.jozait.kanban.domain.Group;
import fr.jozait.kanban.repository.GroupRepository;
import fr.jozait.kanban.service.GroupService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${api.base.url}/groups")
@SecurityRequirement(name = "KANBAN API")
public class GroupController {

  private final GroupRepository groupRepository;
  private final GroupService groupService;

  public GroupController(GroupRepository groupRepository, GroupService groupService) {
    this.groupRepository = groupRepository;
    this.groupService = groupService;
  }

  @GetMapping("/")
  public ResponseEntity<List<Group>> findAll() {
    var groups = groupRepository.findAll();

    return ResponseEntity.ok(groups);
  }
}
