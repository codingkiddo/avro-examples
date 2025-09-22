package com.codingkiddo.avro.consumer;

import com.codingkiddo.avro.schema.User;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class UserConsumer {

    @KafkaListener(topics = "users-avro", groupId = "users-avro-group")
    public void listen(User user) {
        System.out.println("[Consumer] Received User => id=" + user.getId() + ", name=" + user.getName() + ", email=" + user.getEmail());
    }
}
