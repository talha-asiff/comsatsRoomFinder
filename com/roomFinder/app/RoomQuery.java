package roomFinder.app;

import java.util.ArrayList;

public class RoomQuery {
    public String FindRoom(String roomName, ArrayList<Room> rooms){
        System.out.println("No err in RQ class");
        for(Room r : rooms){
            if(r.getRoomNumber().equals(roomName)){
                return r.currentSlotPrintAll();
            }
        }
        return "                   not found";
    }
}
