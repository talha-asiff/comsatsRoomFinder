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
    public String classTimeTable(String classname, ArrayList<Room> rooms){
        StringBuilder x = new StringBuilder();
        for(Room r : rooms){
            int i = 0;
            for(String s : r.getSectionsList()){
                i++;
                if(s.equals(classname)){
                    x.append(String.format("%-20s %-20s %-20s%n ", r.getRoomNumber(), r.getBlock(), Integer.toString(i)));
                    i = 0;
                    break;
                }
            }
            i = 0;
        }
        return x.toString();
    }
}
