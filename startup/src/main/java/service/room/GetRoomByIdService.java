package service.room;

import domain.Room;
import repository.RoomDao;

/**
 *
 * @author Desbele Beihu
 */
public class GetRoomByIdService {
    private int id;
    
    public GetRoomByIdService(int id){
        this.id= id;
    }
    public Room execute(){
        return new RoomDao().getById(id);
    }
    
}
