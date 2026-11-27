package com.skynetixsystems.course.core; /**
 * STREAM HANDLING (JAVA I/O) - Java 17
 * Focus: stream chaining, buffering, filtering bytes, data streams,
 * object serialization, and safe resource closing.
 * Run: javac StreamHandling.java && java StreamHandling
 *
 * Note: Java Object Serialization is shown for learning. For modern
 * application APIs, prefer explicit formats such as JSON or Protocol Buffers.
 */
import java.io.*;
import java.nio.file.*;

public class StreamHandling {
    public static void main(String[] args) {
        Path folder = Path.of("java-stream-demo");
        Path dataFile = folder.resolve("data.bin");
        Path objectFile = folder.resolve("person.ser");

        try {
            Files.createDirectories(folder);

            // 1. Chaining streams: buffered data output wraps a file stream
            try (DataOutputStream out = new DataOutputStream(
                    new BufferedOutputStream(new FileOutputStream(dataFile.toFile())))) {
                out.writeInt(101);
                out.writeUTF("SkyNetix");
                out.writeDouble(99.5);
            }

            // Read values in exactly the same order and types
            try (DataInputStream in = new DataInputStream(
                    new BufferedInputStream(new FileInputStream(dataFile.toFile())))) {
                int id = in.readInt();
                String company = in.readUTF();
                double score = in.readDouble();
                System.out.println("Data stream: " + id + ", " + company + ", " + score);
            }

            // 2. FilterInputStream: count bytes as they are read
            try (CountingInputStream in = new CountingInputStream(
                    new FileInputStream(dataFile.toFile()))) {
                while (in.read() != -1) { /* consume stream */ }
                System.out.println("Bytes consumed: " + in.getCount());
            }

            // 3. Object streams: serialize and deserialize a Serializable object
            Person person = new Person("Aarav", 28);
            try (ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream(objectFile.toFile()))) {
                out.writeObject(person);
            }

            try (ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(objectFile.toFile()))) {
                Person restored = (Person) in.readObject();
                System.out.println("Restored object: " + restored);
            }

            System.out.println("Files created under: " + folder.toAbsolutePath());
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Stream operation failed: " + ex.getMessage());
        }
    }

    // A small custom FilterInputStream that counts bytes read
    static class CountingInputStream extends FilterInputStream {
        private long count;
        CountingInputStream(InputStream input) { super(input); }

        @Override
        public int read() throws IOException {
            int value = super.read();
            if (value != -1) count++;
            return value;
        }

        long getCount() { return count; }
    }

    static class Person implements Serializable {
        private static final long serialVersionUID = 1L;
        private final String name;
        private final int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }
}
