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
