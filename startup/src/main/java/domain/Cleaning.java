package domain;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Cleaning representerar en städning: vem (employeeId) som städade vilket rum
 * (roomId) och när (cleaningTime).
 *
 * @author Desbele Berihu
 */
public class Cleaning {

    private int id;
    private int employeeId;
    private int roomId;
    private LocalDateTime cleaningTime;

    public Cleaning(int id, int employeeId, int roomId, LocalDateTime cleaningTime) {

        if (id < 0) {
            throw new IllegalArgumentException("Id får inte vara negativt");
        }
        if (employeeId <= 0) {
            throw new IllegalArgumentException("employeeId måste vara > 0");
        }
        if (roomId <= 0) {
            throw new IllegalArgumentException("roomId måste vara > 0");
        }
        if (cleaningTime == null) {
            throw new IllegalArgumentException("cleaningTime får inte vara null");
        }

        this.id = id;
        this.employeeId = employeeId;
        this.roomId = roomId;
        this.cleaningTime = cleaningTime;
    }

    public Cleaning(int employeeId, int roomId, LocalDateTime cleaningTime) {
        this(0, employeeId, roomId, cleaningTime);
    }

    public int getId() {
        return id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public int getRoomId() {
        return roomId;
    }

    public LocalDateTime getCleaningTime() {
        return cleaningTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Cleaning)) {
            return false;
        }

        Cleaning that = (Cleaning) o;

        return id == that.id
                && employeeId == that.employeeId
                && roomId == that.roomId
                && Objects.equals(cleaningTime, that.cleaningTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, employeeId, roomId, cleaningTime);
    }

    @Override
    public String toString() {
        return "Cleaning{id=" + id
                + ", employeeId=" + employeeId
                + ", roomId=" + roomId
                + ", cleaningTime=" + cleaningTime
                + '}';
    }
}
