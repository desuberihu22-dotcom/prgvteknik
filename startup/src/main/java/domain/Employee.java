package domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author Desbele Berihu
 */
public class Employee {

    private int id;
    private String firstName;
    private String lastName;
    private int birthYear;
    private int cardId;

    public Employee(String firstName, String lastName, int birthYear, int cardId) {
        this(0, firstName, lastName, birthYear, cardId);
    }

    public Employee(int id, String firstName, String lastName, int birthYear, int cardId) {
        setId(id);
        setFirstName(firstName);
        setLastName(lastName);
        setBirthYear(birthYear);
        setCardId(cardId);
    }

    public Employee(int id, String firstName, String lastName, int birthYear) {
        this(id, firstName, lastName, birthYear, 0);
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    private void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id får inte vara negativt");
        }
        this.id = id;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank() || firstName.length() > 50) {
            throw new IllegalArgumentException("Förnamn får inte vara tomt och max 50 tecken");
        }
        this.firstName = firstName.trim();
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank() || lastName.length() > 50) {
            throw new IllegalArgumentException("Efternamn får inte vara tomt och max 50 tecken");
        }
        this.lastName = lastName.trim();
    }

    public final void setBirthYear(int birthYear) {
        int currentYear = LocalDate.now().getYear();
        if (birthYear <= 1900 || birthYear > currentYear) {
            throw new IllegalArgumentException("Födelseår är ogiltigt");
        }
        this.birthYear = birthYear;
    }

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        if (cardId < 0) {
            throw new IllegalArgumentException("cardId får inte vara negativt");
        }
        this.cardId = cardId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Employee)) {
            return false;
        }

        Employee that = (Employee) o;

        return id == that.id
                && birthYear == that.birthYear
                && cardId == that.cardId
                && Objects.equals(firstName, that.firstName)
                && Objects.equals(lastName, that.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, birthYear, cardId);
    }

    @Override
    public String toString() {
        return "Employee{id=" + id
                + ", firstName=" + firstName
                + ", lastName=" + lastName
                + ", birthYear=" + birthYear
                + ", cardId=" + cardId
                + "}";
    }
}
