/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.room;

import domain.Room;
import java.util.List;
import repository.RoomDao;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllRoomService {
    
    public List<Room> execute (){
        return new RoomDao().findAll();
    }
    
}
