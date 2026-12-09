package roomFinder.app;

import java.util.ArrayList;

interface Query {
    public String FindRoom(String roomName, ArrayList<Room> rooms);
    public String classTimeTable(String classname, ArrayList<Room> rooms);
} 
