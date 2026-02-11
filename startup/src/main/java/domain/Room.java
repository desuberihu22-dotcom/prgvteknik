/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 * Room är en entitet som beskriver ett rum i systemet.
 *
 * Ett rum behöver ett id för att kunna identifieras i databasen, ett namn för
 * att vara lätt att förstå, en area som beskriver hur stort rummet är, samt en
 * temperatur.
 *
 * roomTemperature används för att visa rummets temperatur i grader Celsius.
 *
 * @author Desbele Berihu
 */
public class Room {

    private int id;
    private String roomName;
    private int area;
    private double roomTemperature;

    /**
     * Skapar ett nytt rum som ännu inte finns i databasen. Id sätts till 0 och
     * kommer att skapas av databasen.
     *
     * @param roomName rummets namn
     * @param area rummets area
     * @param roomTemperature rummets temperatur i grader Celsius
     */
    public Room(String roomName, int area, double roomTemperature) {
        this(0, roomName, area, roomTemperature);
    }

    /**
     * Skapar ett rum som redan finns i databasen.
     *
     * @param id rummets id
     * @param roomName rummets namn
     * @param area rummets area
     * @param roomTemperature rummets temperatur i grader Celsius
     */
    public Room(int id, String roomName, int area, double roomTemperature) {
        setId(id);
        setRoomName(roomName);
        setArea(area);
        setRoomTemperature(roomTemperature);
    }

    /**
     * Returnerar rummets id.
     *
     * @return rummets id
     */
    public int getId() {
        return id;
    }

    /**
     * Sätter id för rummet. Id får inte vara negativt. Värdet 0 används för nya
     * rum som ännu inte sparats.
     *
     * @param id rummets id
     */
    private void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id får inte vara negativt");
        }
        this.id = id;
    }

    /**
     * Returnerar rummets namn.
     *
     * @return rummets namn
     */
    public String getRoomName() {
        return roomName;
    }

    /**
     * Sätter rummets namn. Namnet får inte vara null, tomt eller längre än 50
     * tecken.
     *
     * @param roomName rummets namn
     */
    public void setRoomName(String roomName) {
        if (roomName == null || roomName.isBlank() || roomName.length() > 50) {
            throw new IllegalArgumentException(
                    "Rumsnamn får inte vara tomt och inte längre än 50 tecken"
            );
        }
        this.roomName = roomName.trim();
    }

    /**
     * Returnerar rummets area.
     *
     * @return rummets area
     */
    public int getArea() {
        return area;
    }

    /**
     * Sätter rummets area. Arean måste vara större än 0.
     *
     * @param area rummets area
     */
    public void setArea(int area) {
        if (area <= 0) {
            throw new IllegalArgumentException("Area måste vara större än 0");
        }
        this.area = area;
    }

    /**
     * Returnerar rummets temperatur.
     *
     * @return rummets temperatur i grader Celsius
     */
    public double getRoomTemperature() {
        return roomTemperature;
    }

    /**
     * Sätter rummets temperatur.
     *
     * Temperaturen valideras enligt Folkhälsomyndighetens rekommendationer för
     * inomhusmiljöer. En rumstemperatur bör därför ligga mellan 18 och 24
     * grader Celsius.
     *
     * @param roomTemperature rummets temperatur i grader Celsius
     * @throws IllegalArgumentException om temperaturen är lägre än 18 °C eller
     * högre än 24 °C
     */
    public void setRoomTemperature(double roomTemperature) {
        if (roomTemperature < 18.0 || roomTemperature > 24.0) {
            throw new IllegalArgumentException(
                    "Rumstemperatur ska vara mellan 18 och 24 grader Celsius"
            );
        }
        this.roomTemperature = roomTemperature;
    }

    /**
     * Returnerar en text som beskriver rummet.
     *
     * @return textrepresentation av rummet
     */
    @Override
    public String toString() {
        return "Room{id=" + id + ", roomName=" + roomName + ", area=" + area + ", roomTemperature=" + roomTemperature + '}';
    }
}
