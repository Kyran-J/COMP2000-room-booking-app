package com.example.comp2000setexercisexmls;

import java.util.ArrayList;
import java.util.List;

public class Room {

    final int id, capacity;
    final String name, type;

    Room(int id, String name, String type, int capacity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.capacity = capacity;
    }
    static List<Room> getAllRooms(){
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room(1, "Room 1", "Meeting", 4));
        rooms.add(new Room(2, "Room 2", "Meeting", 8));
        rooms.add(new Room(3, "Room 3", "Seminar", 20));
        rooms.add(new Room(4, "Room 4", "Meeting", 6));
        rooms.add(new Room(5, "Room 5", "Meeting", 4));
        rooms.add(new Room(6, "Room 6", "Seminar", 30));
        rooms.add(new Room(7, "Room 7", "Meeting", 10));
        return rooms;
    }
}
