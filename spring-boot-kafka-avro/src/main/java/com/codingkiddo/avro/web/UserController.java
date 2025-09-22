package com.codingkiddo.avro.web;

import com.codingkiddo.avro.producer.UserProducer;
import com.codingkiddo.avro.schema.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserProducer producer;

    public UserController(UserProducer producer) {
        this.producer = producer;
    }

    // POST /api/users  { "id": 1, "name": "Vinod", "email": "vinod@codingkiddo.com" }
    @PostMapping
    public ResponseEntity<String> publish(@RequestBody UserDto dto) {
        User user = User.newBuilder()
                .setId(dto.id())
                .setName(dto.name())
                .setEmail(dto.email())
                .build();
        producer.send(user);
        return ResponseEntity.ok("Published to Kafka topic users-avro");
    }

    public record UserDto(int id, String name, String email) {}
}
