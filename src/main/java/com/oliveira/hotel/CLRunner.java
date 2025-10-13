package com.oliveira.hotel;

import com.oliveira.hotel.data.entity.Room;
import com.oliveira.hotel.data.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CLRunner implements CommandLineRunner {
    private final RoomRepository roomRepository;

    public CLRunner(RoomRepository roomRepository){
        this.roomRepository = roomRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        List<Room> rooms = roomRepository.findAll();
        Optional<Room> room = roomRepository.findByRoomNumberIgnoreCase("V2");
        System.out.println(room);
        for(Room r : rooms){
            System.out.println(r);
        }
    }
}
