/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.room;

import domain.Room;
import repository.RoomDao;

/**
 *
 * @author Desbele Beihu
 */
public class SaveRoomService {

    private Room room;

    public SaveRoomService(Room room) {
        this.room = room;

    }

    public Room execute() {
        return new RoomDao().save(room);
    }

}
