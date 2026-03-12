import lombok.AccessLevel;
import lombok.SneakyThrows;
import lombok.experimental.FieldDefaults;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentMatchers;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.FileNotFoundException;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
class HorseTest {

    String name = "Lucky";
    double speed = 8;
    double distance = 5;

    @Test
    void testConstructor_ShouldThrowIllegalArgumentException_WhenFirstArgsIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Horse(null, speed));
    }


    @Test
    void testConstructor_ShouldOMessageText_WhenNameIsNull() {
        String expectedMessage = "Name cannot be null.";

        var exception = assertThrows(IllegalArgumentException.class, () -> new Horse(null, speed));
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage);
    }
    //посмотреть еще вариант


    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void testConstructor_ShouldMessageText_WhenNameIsSpaceChar(String name) {
        assertThrows(IllegalArgumentException.class, () -> new Horse(name, 12));
    }

    //https://stackoverflow.com/questions/11863503/whitespaces-in-java
    @ParameterizedTest
    @ValueSource(strings = {"", "\t", "\s", "\n", "\r", "\f"})
    void testConstructor_ShouldMessageText_WhenNameIsSpaceChars(String name) {
        assertEquals("Name cannot be blank.",
                assertThrows(IllegalArgumentException.class,
                        () -> new Horse(name, 6)).getMessage());
    }

    //test{Method}_Should{Do}_When{Condition}
    //test_Constructor_ShouldOutputMessageCorrectly_WhenNameIsSpaceChar

    @Test
    void testConstructor_ShouldThrowIllegalArgumentException_WhenSpeedIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Horse("Lucky", -speed));
    }

    @Test
    void testConstructor_ShouldMessageText_WhenSpeedIsNegative() {
        assertEquals("Speed cannot be negative.",
                assertThrows(IllegalArgumentException.class,
                        () -> new Horse("Lucky", -2)).getMessage());

    }

    @Test
    void testConstructor_ShouldOutputExceptionCorrectly_WhenDistanceIsNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new Horse("Lucky", 2, -5));
    }

    @Test
    void testConstructor_ShouldOutputMessageCorrectly_WhenDistanceIsNegative() {
        assertEquals("Distance cannot be negative.",
                assertThrows(IllegalArgumentException.class,
                        () -> new Horse("Lucky", 2, -4)).getMessage());
    }

    @Test
    void testMethodGetName_ShouldReturnString_WhenFirstArgName() {
        Horse horse = new Horse("Lucky", 12);
        assertEquals("Lucky", horse.getName());
    }

    @Test
    @SneakyThrows
    void testMethodGetName_ShouldReturnString_WhenFirstArgName_UseReflection() {
        String exceptedName = "Lucky";

        Horse horse = new Horse("Lucky", speed);
        Field field = Horse.class.getDeclaredField("name");
        field.setAccessible(true);
        String actualName = (String) field.get(horse);

        assertEquals(exceptedName, actualName);
    }


    @Test
    @SneakyThrows
    void testMethodGetSpeed_ShouldReturnNumber_WhenSecondArgSpeed_UseReflection() {
        double exceptedSpeed = 8;

        Horse horse = new Horse(name, speed, distance);
        Field field = Horse.class.getDeclaredField("speed");
        field.setAccessible(true);
        double actualSpeed = (double) field.get(horse);

        assertEquals(exceptedSpeed, actualSpeed);
    }

    @Test
    @SneakyThrows
    void testMethodGetDistance_ShouldReturnNumber_WhenThirdArgDistance_UseReflection() {
        double exceptedDistance = 5;

        Horse horse = new Horse(name, speed, distance);
        Field field = Horse.class.getDeclaredField("distance");
        field.setAccessible(true);
        double actualDistance = (double) field.get(horse);

        assertEquals(exceptedDistance, actualDistance);

    }

    @Test
    @SneakyThrows
    void testMethodGetDistance_ShouldReturnZero_WhenTwoArgs_UseReflection() {
        double exceptedDistance = 0;

        Horse horse = new Horse(name, speed);
        Field field = Horse.class.getDeclaredField("distance");
        field.setAccessible(true);
        double actualDistance = (double) field.get(horse);

        assertEquals(exceptedDistance, actualDistance);
    }

    @Test
    void testMove_ShouldInvokeRandomDouble_WhenMethodCalled() {
        try (MockedStatic<Horse> mockedStatic = Mockito.mockStatic(Horse.class)) {
            Horse horse = new Horse(name, speed, distance);
            horse.move();

            mockedStatic.verify(() -> Horse.getRandomDouble(ArgumentMatchers.eq(0.2), ArgumentMatchers.anyDouble()));
        }
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, 1})
    void testMove_ShouldCalculateDistance_WhenMethodCalled1(double fakeValue) {
        Horse horse = new Horse(name, speed, distance);

        double expectedDistance = horse.getDistance() + horse.getSpeed() * fakeValue;

        try (MockedStatic<Horse> mockedStatic = Mockito.mockStatic(Horse.class)) {

            mockedStatic.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(fakeValue);
            horse.move();
            double actualDistance = horse.getDistance();

            assertEquals(expectedDistance, actualDistance);
        }
    }


}