import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.exercise.Choice;
import com.exercise.GameResult;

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
}
