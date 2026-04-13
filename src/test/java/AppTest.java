import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void testInheritance() {
        Dog d = new Dog("Tommy");
        assertTrue(d instanceof Animal);
    }
}