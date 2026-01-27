/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author Desbele Berihu
 */
public class Employee {

    private int id;
    private String firstName;
    private String lastName;
    private int birthYear;

    public Employee(String firstName, String lastName, int birthYear) {
        this(0, firstName, lastName, birthYear);
    }

    public Employee(int id, String firstName, String lastName, int birthYear) {
        setId(id);
        this.firstName = firstName;
        this.lastName = lastName;
        setBirthYear(birthYear);
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public final void setBirthYear(int birthYear) {
        if (birthYear < 2027) {
            this.birthYear = birthYear;
        }
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", birthYear=" + birthYear + '}';
    }

}
