/* (C)2024 */
package fr.jozait.kanban.service.board;

import fr.jozait.kanban.domain.StatusObject;
import fr.jozait.kanban.domain.board.Board;
import fr.jozait.kanban.exception.KanbanException;
import fr.jozait.kanban.repository.BoardRepository;
import fr.jozait.kanban.service.UserService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class BoardService {

  private static final String DELETE_BOARD_MESSAGE = "The board '%s' has been deleted.";
  private final BoardRepository boardRepository;
  private final UserService userService;

  public BoardService(BoardRepository boardRepository, UserService userService) {
    this.boardRepository = boardRepository;
    this.userService = userService;
  }

  public List<Board> findAuthenticatedUserBoards(Authentication authentication) {
    var userId = userService.getUserId(authentication);

    return boardRepository.findAllByUserIdOrderByName(userId);
  }

  public Board create(String name, Authentication authentication) {
    var userId = userService.getUserId(authentication);

    Board board = new Board(name, userId);
    return boardRepository.save(board);
  }

  public Board findByIdAndUserId(String id, Authentication authentication) {
    var userId = userService.getUserId(authentication);

    var boardOpt = boardRepository.findByIdAndUserId(id, userId);
    boardOpt.orElseThrow(() -> KanbanException.BOARD_DOES_NOT_EXIST);
    return boardOpt.get();
  }

  public Board update(String id, String name, Authentication authentication) {

    var board = findByIdAndUserId(id, authentication);

    board.setName(name);
    return boardRepository.save(board);
  }

  public StatusObject<Board> delete(String id, Authentication authentication) {
    var board = findByIdAndUserId(id, authentication);

    boardRepository.deleteById(board.getId());
    return StatusObject.of(DELETE_BOARD_MESSAGE.formatted(board.getName()), HttpStatus.OK, board);
  }
}
