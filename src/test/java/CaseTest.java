import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.exercise.Choice;
import com.exercise.GameResult;
import com.exercise.Game;
import com.exercise.Player;

public class CaseTest {
    
    @Test
    void choice_enum_should_have_three_values() {
        Choice[] choices = Choice.values();
        assertEquals(3, choices.length);
    }
    
    @Test
    void choice_enum_should_contain_rock_paper_scissors() {
        assertNotNull(Choice.ROCK);
        assertNotNull(Choice.PAPER);
        assertNotNull(Choice.SCISSORS);
    }
    
    @Test
    void gameResult_enum_should_have_three_values() {
        GameResult[] results = GameResult.values();
        assertEquals(3, results.length);
    }
    
    @Test
    void gameResult_enum_should_contain_player1_win_player2_win_draw() {
        assertNotNull(GameResult.PLAYER1_WIN);
        assertNotNull(GameResult.PLAYER2_WIN);
        assertNotNull(GameResult.DRAW);
    }
    
    @Test
    void rock_vs_rock_should_be_draw() {
        GameResult result = Game.judge(Choice.ROCK, Choice.ROCK);
        assertEquals(GameResult.DRAW, result);
    }
    
    @Test
    void paper_vs_paper_should_be_draw() {
        GameResult result = Game.judge(Choice.PAPER, Choice.PAPER);
        assertEquals(GameResult.DRAW, result);
    }
    
    @Test
    void scissors_vs_scissors_should_be_draw() {
        GameResult result = Game.judge(Choice.SCISSORS, Choice.SCISSORS);
        assertEquals(GameResult.DRAW, result);
    }
    
    @Test
    void rock_vs_scissors_should_be_player1_win() {
        GameResult result = Game.judge(Choice.ROCK, Choice.SCISSORS);
        assertEquals(GameResult.PLAYER1_WIN, result);
    }
    
    @Test
    void paper_vs_rock_should_be_player1_win() {
        GameResult result = Game.judge(Choice.PAPER, Choice.ROCK);
        assertEquals(GameResult.PLAYER1_WIN, result);
    }
    
    @Test
    void scissors_vs_paper_should_be_player1_win() {
        GameResult result = Game.judge(Choice.SCISSORS, Choice.PAPER);
        assertEquals(GameResult.PLAYER1_WIN, result);
    }
    
    @Test
    void scissors_vs_rock_should_be_player2_win() {
        GameResult result = Game.judge(Choice.SCISSORS, Choice.ROCK);
        assertEquals(GameResult.PLAYER2_WIN, result);
    }
    
    @Test
    void rock_vs_paper_should_be_player2_win() {
        GameResult result = Game.judge(Choice.ROCK, Choice.PAPER);
        assertEquals(GameResult.PLAYER2_WIN, result);
    }
    
    @Test
    void paper_vs_scissors_should_be_player2_win() {
        GameResult result = Game.judge(Choice.PAPER, Choice.SCISSORS);
        assertEquals(GameResult.PLAYER2_WIN, result);
    }
    
    @Test
    void judge_should_throw_exception_when_player1_choice_is_null() {
        assertThrows(IllegalArgumentException.class, () -> {
            Game.judge(null, Choice.ROCK);
        });
    }
    
    @Test
    void judge_should_throw_exception_when_player2_choice_is_null() {
        assertThrows(IllegalArgumentException.class, () -> {
            Game.judge(Choice.ROCK, null);
        });
    }
    
    @Test
    void judge_should_throw_exception_when_both_choices_are_null() {
        assertThrows(IllegalArgumentException.class, () -> {
            Game.judge(null, null);
        });
    }
    
    @Test
    void player_should_have_name() {
        Player player = new Player("Alice");
        assertEquals("Alice", player.getName());
    }
    
    @Test
    void player_should_set_and_get_choice() {
        Player player = new Player("Bob");
        player.setChoice(Choice.ROCK);
        assertEquals(Choice.ROCK, player.getChoice());
    }
    
    @Test
    void player_choice_should_be_choice_enum() {
        Player player = new Player("Charlie");
        player.setChoice(Choice.PAPER);
        assertTrue(player.getChoice() instanceof Choice);
        assertEquals(Choice.PAPER, player.getChoice());
    }
    
    @Test
    void player_should_throw_exception_when_name_is_null() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Player(null);
        });
    }
    
    @Test
    void player_should_throw_exception_when_name_is_empty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Player("");
        });
    }
    
    @Test
    void complete_game_flow_should_work_player1_wins() {
        // Given: 두 플레이어 생성
        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");
        
        // When: 플레이어들이 선택하고 게임 판정
        player1.setChoice(Choice.ROCK);
        player2.setChoice(Choice.SCISSORS);
        GameResult result = Game.judge(player1.getChoice(), player2.getChoice());
        
        // Then: 결과 확인
        assertEquals(GameResult.PLAYER1_WIN, result);
        assertEquals("Alice", player1.getName());
        assertEquals("Bob", player2.getName());
        assertEquals(Choice.ROCK, player1.getChoice());
        assertEquals(Choice.SCISSORS, player2.getChoice());
    }
    
    @Test
    void complete_game_flow_should_work_draw() {
        // Given: 두 플레이어 생성
        Player player1 = new Player("Charlie");
        Player player2 = new Player("Diana");
        
        // When: 같은 선택으로 무승부
        player1.setChoice(Choice.PAPER);
        player2.setChoice(Choice.PAPER);
        GameResult result = Game.judge(player1.getChoice(), player2.getChoice());
        
        // Then: 무승부 확인
        assertEquals(GameResult.DRAW, result);
        assertEquals(Choice.PAPER, player1.getChoice());
        assertEquals(Choice.PAPER, player2.getChoice());
    }
    
    @Test
    void multiple_rounds_should_work() {
        // Given: 두 플레이어 생성
        Player player1 = new Player("Eve");
        Player player2 = new Player("Frank");
        
        // Round 1: Player1 wins
        player1.setChoice(Choice.SCISSORS);
        player2.setChoice(Choice.PAPER);
        GameResult round1 = Game.judge(player1.getChoice(), player2.getChoice());
        assertEquals(GameResult.PLAYER1_WIN, round1);
        
        // Round 2: Player2 wins
        player1.setChoice(Choice.ROCK);
        player2.setChoice(Choice.PAPER);
        GameResult round2 = Game.judge(player1.getChoice(), player2.getChoice());
        assertEquals(GameResult.PLAYER2_WIN, round2);
        
        // Round 3: Draw
        player1.setChoice(Choice.SCISSORS);
        player2.setChoice(Choice.SCISSORS);
        GameResult round3 = Game.judge(player1.getChoice(), player2.getChoice());
        assertEquals(GameResult.DRAW, round3);
        
        // Players maintain their names throughout
        assertEquals("Eve", player1.getName());
        assertEquals("Frank", player2.getName());
    }
    
    // === 객체지향 Game 클래스 리팩토링 테스트 ===
    
    @Test
    void oo_game_should_accept_two_players_in_constructor() {
        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");
        
        Game game = new Game(player1, player2);
        
        assertNotNull(game);
    }
    
    @Test
    void oo_game_should_return_player1() {
        Player player1 = new Player("Charlie");
        Player player2 = new Player("Diana");
        
        Game game = new Game(player1, player2);
        
        assertEquals(player1, game.getPlayer1());
        assertEquals("Charlie", game.getPlayer1().getName());
    }
    
    @Test
    void oo_game_should_return_player2() {
        Player player1 = new Player("Eve");
        Player player2 = new Player("Frank");
        
        Game game = new Game(player1, player2);
        
        assertEquals(player2, game.getPlayer2());
        assertEquals("Frank", game.getPlayer2().getName());
    }
    
    @Test
    void oo_game_judge_should_return_player1_win() {
        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");
        player1.setChoice(Choice.ROCK);
        player2.setChoice(Choice.SCISSORS);
        
        Game game = new Game(player1, player2);
        GameResult result = game.judge();
        
        assertEquals(GameResult.PLAYER1_WIN, result);
    }
    
    @Test
    void oo_game_judge_should_return_player2_win() {
        Player player1 = new Player("Charlie");
        Player player2 = new Player("Diana");
        player1.setChoice(Choice.SCISSORS);
        player2.setChoice(Choice.ROCK);
        
        Game game = new Game(player1, player2);
        GameResult result = game.judge();
        
        assertEquals(GameResult.PLAYER2_WIN, result);
    }
    
    @Test
    void oo_game_judge_should_return_draw() {
        Player player1 = new Player("Eve");
        Player player2 = new Player("Frank");
        player1.setChoice(Choice.PAPER);
        player2.setChoice(Choice.PAPER);
        
        Game game = new Game(player1, player2);
        GameResult result = game.judge();
        
        assertEquals(GameResult.DRAW, result);
    }
    
    @Test
    void oo_game_should_throw_exception_when_player1_is_null() {
        Player player2 = new Player("Bob");
        
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(null, player2);
        });
    }
    
    @Test
    void oo_game_should_throw_exception_when_player2_is_null() {
        Player player1 = new Player("Alice");
        
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(player1, null);
        });
    }
    
    @Test
    void oo_game_should_throw_exception_when_both_players_null() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(null, null);
        });
    }
    
    @Test
    void oo_game_judge_should_throw_exception_when_player_choice_is_null() {
        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");
        player1.setChoice(Choice.ROCK);
        // player2 choice is null
        
        Game game = new Game(player1, player2);
        
        assertThrows(IllegalArgumentException.class, () -> {
            game.judge();
        });
    }
    
    @Test
    void oo_complete_game_flow_should_work() {
        // Given: 객체지향 방식으로 게임 생성
        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");
        player1.setChoice(Choice.ROCK);
        player2.setChoice(Choice.SCISSORS);
        
        Game game = new Game(player1, player2);
        
        // When: 게임 판정
        GameResult result = game.judge();
        
        // Then: 결과 확인 및 플레이어 정보 유지
        assertEquals(GameResult.PLAYER1_WIN, result);
        assertEquals("Alice", game.getPlayer1().getName());
        assertEquals("Bob", game.getPlayer2().getName());
        assertEquals(Choice.ROCK, game.getPlayer1().getChoice());
        assertEquals(Choice.SCISSORS, game.getPlayer2().getChoice());
    }
    
    @Test
    void oo_multiple_rounds_should_work() {
        // Given: 하나의 Game 객체로 여러 라운드
        Player player1 = new Player("Charlie");
        Player player2 = new Player("Diana");
        Game game = new Game(player1, player2);
        
        // Round 1: Player1 wins
        player1.setChoice(Choice.PAPER);
        player2.setChoice(Choice.ROCK);
        GameResult round1 = game.judge();
        assertEquals(GameResult.PLAYER1_WIN, round1);
        
        // Round 2: Player2 wins  
        player1.setChoice(Choice.SCISSORS);
        player2.setChoice(Choice.ROCK);
        GameResult round2 = game.judge();
        assertEquals(GameResult.PLAYER2_WIN, round2);
        
        // Round 3: Draw
        player1.setChoice(Choice.ROCK);
        player2.setChoice(Choice.ROCK);
        GameResult round3 = game.judge();
        assertEquals(GameResult.DRAW, round3);
        
        // Players maintained throughout
        assertEquals("Charlie", game.getPlayer1().getName());
        assertEquals("Diana", game.getPlayer2().getName());
    }
    
    @Test
    void oo_and_static_methods_should_return_same_result() {
        // Given: 같은 선택
        Player player1 = new Player("Eve");
        Player player2 = new Player("Frank");
        player1.setChoice(Choice.PAPER);
        player2.setChoice(Choice.SCISSORS);
        
        // When: 객체지향 방식과 static 방식으로 판정
        Game game = new Game(player1, player2);
        GameResult ooResult = game.judge();
        GameResult staticResult = Game.judge(Choice.PAPER, Choice.SCISSORS);
        
        // Then: 결과가 동일해야 함
        assertEquals(staticResult, ooResult);
        assertEquals(GameResult.PLAYER2_WIN, ooResult);
        assertEquals(GameResult.PLAYER2_WIN, staticResult);
    }
}
