package smashcards.Map;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameMapTest {
    
    @Test
    void generateMapGeneratesAllVertex()
    {
        GameMap gameMap = new GameMap(true);
        
        assertEquals(gameMap.getGraph().vertexSet().size(), 15);
    }
}
