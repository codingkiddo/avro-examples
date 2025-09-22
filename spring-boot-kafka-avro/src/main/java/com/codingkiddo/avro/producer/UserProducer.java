package com.codingkiddo.avro.producer;

import com.codingkiddo.avro.schema.User;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class UserProducer {
    private final KafkaTemplate<String, User> template;
    public static final String TOPIC = "users-avro";

    public UserProducer(KafkaTemplate<String, User> template) {
        this.template = template;
    }

    public void send(User user) {
        template.send(new ProducerRecord<>(TOPIC, String.valueOf(user.getId()), user));
    }
}
