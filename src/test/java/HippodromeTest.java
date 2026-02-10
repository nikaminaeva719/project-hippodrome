import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HippodromeTest {

    private final List<Horse> horses = new ArrayList<>();

    //попробовать через аннотацию
    @Test
    void test_Constructor_ShouldThrowIllegalArgumentException_WhenArgsIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(null));
    }

    @Test
    void test_Constructor_ShouldOMessageText_WhenArgsIsNull() {
        String expectedMessage = "Horses cannot be null.";

        var exception = assertThrows(IllegalArgumentException.class, () -> new Hippodrome(null));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    @Test
    void test_Constructor_ShouldThrowIllegalArgumentException_WhenListIsEmpty() {
        List<Horse> emptyList = Collections.emptyList();

        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(emptyList));
    }

    @Test
    void test_Constructor_ShouldMessageText_WhenListIsEmpty() {
        String expectedMessage = "Horses cannot be empty.";

        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Hippodrome(horses));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    //придумать другое название

    @Test
    void test_MethodGetHorses_ShouldReturnSameListObjects() {
        List<Horse> testList = new ArrayList<>();
        for (int i = 0; i < 30; i++) {
            testList.add(new Horse("Horse " + i, 1.0 * i, 1.0 * i));
        }

        Hippodrome hippodrome = new Hippodrome(testList);
        List<Horse> actualList = hippodrome.getHorses();

        assertIterableEquals(testList, actualList);
    }


}