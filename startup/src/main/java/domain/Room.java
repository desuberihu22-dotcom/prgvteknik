/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author Desbele Berihu
 */
public class Room {

    private int id;
    private String roomName;
    private int area;
    private int employeeId;

    // Nytt rum utan id (id sätts av databasen)
    public Room(String roomName, int area, int employeeId) {
        this(0, roomName, area, employeeId);
    }

    // Rum med id (finns redan i databasen)
    public Room(int id, String roomName, int area, int employeeId) {
        setId(id);
        setRoomName(roomName);
        setArea(area);
        setEmployeeId(employeeId);
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        if (roomName == null || roomName.isBlank()) {
            System.err.println("Rumsnamn får inte vara tomt");
            return;
        }
        this.roomName = roomName.trim();
    }

    public int getArea() {
        return area;
    }

    public void setArea(int area) {
        if (area <= 0) {
            System.err.println("Area måste vara större än 0");
            return;
        }
        this.area = area;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        if (employeeId <= 0) {
            System.err.println("employee_id måste vara större än 0");
            return;
        }
        this.employeeId = employeeId;
    }

    @Override
    public String toString() {
        return "Room{id=" + id + ", roomName=" + roomName + ", area=" + area + ", employeeId=" + employeeId + '}';
    }
}
