package domain;

import java.util.Objects;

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
    private int readerId;

    public Room(String roomName, int area, double roomTemperature, int readerId) {
        this(0, roomName, area, roomTemperature, readerId);
    }

    public Room(int id, String roomName, int area, double roomTemperature, int readerId) {
        setId(id);
        setRoomName(roomName);
        setArea(area);
        setRoomTemperature(roomTemperature);
        setReaderId(readerId);
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id får inte vara negativt");
        }
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        if (roomName == null || roomName.isBlank() || roomName.length() > 50) {
            throw new IllegalArgumentException(
                    "Rumsnamn får inte vara tomt och inte längre än 50 tecken"
            );
        }
        this.roomName = roomName.trim();
    }

    public int getArea() {
        return area;
    }

    public void setArea(int area) {
        if (area <= 0) {
            throw new IllegalArgumentException("Area måste vara större än 0");
        }
        this.area = area;
    }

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

    public int getReaderId() {
        return readerId;
    }

    public void setReaderId(int readerId) {
        if (readerId < 0) {
            throw new IllegalArgumentException("readerId får inte vara negativt");
        }
        this.readerId = readerId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Room)) {
            return false;
        }

        Room room = (Room) o;

        return id == room.id
                && area == room.area
                && Double.compare(room.roomTemperature, roomTemperature) == 0
                && readerId == room.readerId
                && Objects.equals(roomName, room.roomName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, roomName, area, roomTemperature, readerId);
    }

    public String toString() {
        return "Room{id=" + id + ", roomName=" + roomName + ", area=" + area + ", roomTemperature=" + roomTemperature + '}';
    }
}
