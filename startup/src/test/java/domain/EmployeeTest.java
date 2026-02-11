package domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Desbele Berihu
 */
class EmployeeTest {

    @Test
    @DisplayName("Skapa employee med giltiga värden ska fungera")
    void createEmployeeWithValidDataShouldSucceed() {
        int currentYear = LocalDate.now().getYear();
        Employee e = new Employee(1, "Anna", "Andersson", currentYear - 20);

        assertEquals(1, e.getId());
        assertEquals("Anna", e.getFirstName());
        assertEquals("Andersson", e.getLastName());
        assertEquals(currentYear - 20, e.getBirthYear());
    }

    @Test
    @DisplayName("Negativt id ska inte vara tillåtet")
    void negativeIdShouldBeRejected() {
        int currentYear = LocalDate.now().getYear();
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(-1, "Anna", "Andersson", currentYear - 20));
    }

    @Test
    @DisplayName("Förnamn får inte vara null")
    void nullFirstNameShouldBeRejected() {
        int currentYear = LocalDate.now().getYear();
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, null, "Andersson", currentYear - 20));
    }

    @Test
    @DisplayName("Förnamn får inte vara tomt eller bara blanksteg")
    void blankFirstNameShouldBeRejected() {
        int currentYear = LocalDate.now().getYear();
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, "   ", "Andersson", currentYear - 20));
    }

    @Test
    @DisplayName("Förnamn får inte vara längre än tillåtet")
    void tooLongFirstNameShouldBeRejected() {
        int currentYear = LocalDate.now().getYear();
        String longName = "A".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, longName, "Andersson", currentYear - 20));
    }

    @Test
    @DisplayName("Förnamn med mellanslag runt ska trimmas")
    void firstNameWithSpacesShouldBeTrimmed() {
        int currentYear = LocalDate.now().getYear();
        Employee e = new Employee(1, "  Anna  ", "Andersson", currentYear - 20);

        assertEquals("Anna", e.getFirstName());
    }

    @Test
    @DisplayName("Efternamn får inte vara null")
    void nullLastNameShouldBeRejected() {
        int currentYear = LocalDate.now().getYear();
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, "Anna", null, currentYear - 20));
    }

    @Test
    @DisplayName("Efternamn får inte vara tomt eller bara blanksteg")
    void blankLastNameShouldBeRejected() {
        int currentYear = LocalDate.now().getYear();
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, "Anna", "   ", currentYear - 20));
    }

    @Test
    @DisplayName("Efternamn får inte vara längre än tillåtet")
    void tooLongLastNameShouldBeRejected() {
        int currentYear = LocalDate.now().getYear();
        String longName = "A".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, "Anna", longName, currentYear - 20));
    }

    @Test
    @DisplayName("Födelseår i framtiden ska inte vara tillåtet")
    void birthYearInFutureShouldBeRejected() {
        int nextYear = LocalDate.now().getYear() + 1;
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, "Anna", "Andersson", nextYear));
    }

    @Test
    @DisplayName("Födelseår får inte vara noll")
    void zeroBirthYearShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, "Anna", "Andersson", 0));
    }

    @Test
    @DisplayName("Födelseår får inte vara negativt")
    void negativeBirthYearShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee(1, "Anna", "Andersson", -1980));
    }

    @Test
    @DisplayName("Giltigt födelseår ska sparas korrekt")
    void validBirthYearShouldBeStored() {
        int currentYear = LocalDate.now().getYear();
        Employee e = new Employee(1, "Anna", "Andersson", currentYear - 30);

        assertEquals(currentYear - 30, e.getBirthYear());
    }
}
