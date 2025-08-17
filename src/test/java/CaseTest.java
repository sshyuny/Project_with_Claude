import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.exercise.Choice;
import com.exercise.GameResult;
import com.exercise.Game;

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
}
