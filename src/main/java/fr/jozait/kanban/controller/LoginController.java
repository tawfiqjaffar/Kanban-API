/* (C)2024 */
package fr.jozait.kanban.controller;

import fr.jozait.kanban.domain.Group;
import fr.jozait.kanban.domain.login.JwtResponse;
import fr.jozait.kanban.domain.login.LoginRequest;
import fr.jozait.kanban.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${api.base.url}")
public class LoginController {

  private final LoginService loginService;

  public LoginController(LoginService loginService) {
    this.loginService = loginService;
  }

  @PostMapping("/login")
  public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest loginRequest) {
    var result = loginService.login(loginRequest);
    return ResponseEntity.ok(result);
  }

  @PostMapping("/register")
  public ResponseEntity<Group> register(@RequestBody LoginRequest loginRequest) {
    var group = loginService.register(loginRequest);
    return ResponseEntity.ok(group);
  }
}
