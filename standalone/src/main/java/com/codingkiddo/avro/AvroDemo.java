package com.codingkiddo.avro;

import com.codingkiddo.avro.schema.User;
import org.apache.avro.file.DataFileReader;
import org.apache.avro.file.DataFileWriter;
import org.apache.avro.io.DatumReader;
import org.apache.avro.io.DatumWriter;
import org.apache.avro.specific.SpecificDatumReader;
import org.apache.avro.specific.SpecificDatumWriter;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class AvroDemo {
    public static void main(String[] args) throws Exception {
        // Build a User record (SpecificRecord generated from User.avsc)
        User user = User.newBuilder()
                .setId(1)
                .setName("Vinod Kumar")
                .setEmail("vinod@codingkiddo.com")
                .build();

        // Serialize to a .avro file
        Path out = Path.of("user.avro");
        DatumWriter<User> userDatumWriter = new SpecificDatumWriter<>(User.class);
        try (DataFileWriter<User> dataFileWriter = new DataFileWriter<>(userDatumWriter)) {
            dataFileWriter.create(user.getSchema(), out.toFile());
            dataFileWriter.append(user);
        }
        System.out.println("Wrote Avro binary: " + out.toAbsolutePath());

        // Deserialize back
        DatumReader<User> userDatumReader = new SpecificDatumReader<>(User.class);
        try (DataFileReader<User> dataFileReader = new DataFileReader<>(new File("user.avro"), userDatumReader)) {
            while (dataFileReader.hasNext()) {
                User u = dataFileReader.next();
                System.out.println("Read user: id=" + u.getId() + ", name=" + u.getName() + ", email=" + u.getEmail());
            }
        }

        // Also show file size
        System.out.println("Binary size (bytes): " + Files.size(out));
    }
}
