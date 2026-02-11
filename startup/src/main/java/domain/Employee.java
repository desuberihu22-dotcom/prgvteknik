package domain;

import java.time.LocalDate;

/**
 *
 * @author Desbele Berihu
 */
public class Employee {

    private int id;
    private String firstName;
    private String lastName;
    private int birthYear;

    // Ny employee utan id (id sätts av databasen)
    public Employee(String firstName, String lastName, int birthYear) {
        this(0, firstName, lastName, birthYear);
    }

    // Employee med id (finns redan i databasen)
    public Employee(int id, String firstName, String lastName, int birthYear) {
        setId(id);
        setFirstName(firstName);
        setLastName(lastName);
        setBirthYear(birthYear);
    }

    public int getId() {
        return id;
    }

    /**
     * setId är speciell: 0 är tillåtet för nya objekt - negativa värden är inte
     * tillåtna
     */
    private void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id får inte vara negativt");
        }
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    /**
     * Förnamn får inte vara null eller tomt och inte längre än 50 tecken.
     */
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank() || firstName.length() > 50) {
            throw new IllegalArgumentException("Förnamn får inte vara tomt och inte längre än 50 tecken");
        }
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    /**
     * Efternamn får inte vara null eller tomt och inte längre än 50 tecken.
     */
    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank() || lastName.length() > 50) {
            throw new IllegalArgumentException("LastName får inte vara tomt och inte längre än 50 tecken");
        }
        this.lastName = lastName.trim();
    }

    public int getBirthYear() {
        return birthYear;
    }

    /**
     * Birth year måste vara rimligt. (inte i framtiden)
     */
    public final void setBirthYear(int birthYear) {
        int currentYear = LocalDate.now().getYear();
        if (birthYear <= 1900 || birthYear > currentYear) {
            throw new IllegalArgumentException("Födelseår är ogiltigt");
        }
        this.birthYear = birthYear;
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", birthYear=" + birthYear + '}';
    }
}
