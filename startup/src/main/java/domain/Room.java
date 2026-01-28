/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 * Room är en entitet som beskriver ett rum i systemet.
 *
 * Ett rum behöver ett id för att kunna identifieras i databasen, ett namn för
 * att vara lätt att förstå, samt en area som beskriver hur stort rummet är.
 *
 * employeeId används för att visa vilket employee som är kopplat till rummet. I
 * den här labben används det bara som ett id, men tanken är att kopplingen kan
 * byggas vidare på i nästa labb.
 *
 * @author Desbele Berihu
 */
public class Room {

    private int id;
    private String roomName;
    private int area;
    private int employeeId;

    /**
     * Skapar ett nytt rum som ännu inte finns i databasen. Id sätts till 0 och
     * kommer att skapas av databasen.
     */
    public Room(String roomName, int area, int employeeId) {
        this(0, roomName, area, employeeId);
    }

    /**
     * Skapar ett rum som redan finns i databasen.
     *
     * @param id
     * @param roomName
     * @param area
     *
     */
    public Room(int id, String roomName, int area, int employeeId) {
        setId(id);
        setRoomName(roomName);
        setArea(area);
        setEmployeeId(employeeId);
    }

    /**
     * Returnerar rummets id.
     */
    public int getId() {
        return id;
    }

    /**
     * Sätter id för rummet. Id får inte vara negativt. Värdet 0 används för nya
     * rum som ännu inte sparats.
     */
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id får inte vara negativt");
        }
        this.id = id;
    }

    /**
     * Returnerar rummets namn.
     */
    public String getRoomName() {
        return roomName;
    }

    /**
     * Sätter rummets namn. Namnet får inte vara tomt eller null.
     */
    public void setRoomName(String roomName) {
        if (roomName == null || roomName.isBlank() || roomName.length() > 50) {
            throw new IllegalArgumentException("Rumsnamn får inte vara tomt och inte längre än 50 täcken");
        }
        this.roomName = roomName.trim();
    }

    /**
     * Returnerar rummets area.
     */
    public int getArea() {
        return area;
    }

    /**
     * Sätter rummets area. Arean måste vara större än 0.
     */
    public void setArea(int area) {
        if (area <= 0) {
            throw new IllegalArgumentException("Area måste vara större än 0");
        }
        this.area = area;
    }

    /**
     * Returnerar id på den employee som rummet är kopplat till.
     */
    public int getEmployeeId() {
        return employeeId;
    }

    /**
     * Sätter vilken employee rummet tillhör. Id måste vara större än 0.
     */
    public void setEmployeeId(int employeeId) {
        if (employeeId <= 0) {
            throw new IllegalArgumentException("employee_id måste vara större än 0");
        }
        this.employeeId = employeeId;
    }

    /**
     * Returnerar en text som beskriver rummet.
     */
    @Override
    public String toString() {
        return "Room{id=" + id + ", roomName=" + roomName + ", area=" + area + ", employeeId=" + employeeId + '}';
    }
}
