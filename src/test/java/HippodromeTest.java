import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.verification.VerificationMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class HippodromeTest {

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
        assertThrows(IllegalArgumentException.class, () -> new Hippodrome(Collections.emptyList()));
    }

    @Test
    void test_Constructor_ShouldMessageText_WhenListIsEmpty() {
        String expectedMessage = "Horses cannot be empty.";

        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Hippodrome(Collections.emptyList()));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }

    //придумать другое название

    @Test
    void test_MethodGetHorses_ShouldReturnSameListObjects() {
//        List<Horse> testList = new ArrayList<>();
//        for (int i = 0; i < 30; i++) {
//            testList.add(new Horse("Horse " + i, i, i));
//        }
        List<Horse> horses = IntStream.range(0, 30)
                .mapToObj(i -> new Horse("Horse " + i, i, i))
                .toList();

        Hippodrome hippodrome = new Hippodrome(horses);
        List<Horse> actualList = hippodrome.getHorses();

        assertEquals(horses, actualList);

    }

    @Test
    void test() {
        List<Horse> horseList = IntStream.range(0, 50)
                .mapToObj(i -> Mockito.mock(Horse.class))
                .toList();
        Hippodrome hippodrome = new Hippodrome(horseList);
        hippodrome.move();

        horseList.forEach(horse -> Mockito.verify(horse, Mockito.times(1)).move());
    }

    @Test
    void test2() {
        Horse bucephalus = new Horse("Bucephalus", 1, 10);
        Horse aceOfSpades = new Horse("Ace of Spades", 2, 20);
        Horse zephyr = new Horse("Zephyr", 3, 30);
        Hippodrome hippodrome = new Hippodrome(List.of(bucephalus, aceOfSpades, zephyr));
        assertSame(zephyr, hippodrome.getWinner());
    }


}