/* (C)2024 */
package fr.jozait.kanban.controller;

import fr.jozait.kanban.domain.StatusObject;
import fr.jozait.kanban.domain.board.Board;
import fr.jozait.kanban.service.board.BoardService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestController
@RequestMapping("${api.base.url}/boards")
@SecurityRequirement(name = "KANBAN API")
public class BoardController {

  private final BoardService boardService;

  public BoardController(BoardService boardService) {
    this.boardService = boardService;
  }

  @GetMapping("/")
  public ResponseEntity<List<Board>> findAuthenticatedUserBoards(Authentication authentication) {
    List<Board> boards = boardService.findAuthenticatedUserBoards(authentication);
    return ResponseEntity.ok(boards);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Board> findById(@PathVariable String id, Authentication authentication) {
    Board board = boardService.findByIdAndUserId(id, authentication);

    return ResponseEntity.ok(board);
  }
  @PostMapping("/{name}")
  public ResponseEntity<Board> create(@PathVariable String name, Authentication authentication) {
    Board board = boardService.create(name, authentication);
    return ResponseEntity.ok(board);
  }

  @PutMapping("/{id}/{name}")
  public ResponseEntity<Board> update(@PathVariable String id, @PathVariable String name, Authentication authentication) {
    Board board = boardService.update(id, name, authentication);
    return ResponseEntity.ok(board);
  }


  @DeleteMapping("/{id}")
  public ResponseEntity<StatusObject<Board>> delete(@PathVariable String id, Authentication authentication) {
    StatusObject<Board> result = boardService.delete(id, authentication);

    return ResponseEntity.ok(result);
  }
}
