package com.skynetixsystems.course.core; /**
 * INPUT / OUTPUT STREAMS - Java 17
 * Covers: byte streams, character streams, buffered I/O, file writing,
 * file reading, and try-with-resources.
 * This demo creates a folder named java-io-demo in the current directory.
 * Run: javac IOStreams.java && java IOStreams
 */
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class IOStreams {
    public static void main(String[] args) {
        Path folder = Path.of("java-io-demo");
        Path textFile = folder.resolve("notes.txt");
        Path copyFile = folder.resolve("notes-copy.txt");
        Path binaryFile = folder.resolve("sample.bin");

        try {
            Files.createDirectories(folder);

            // Character I/O: text is read and written using Reader/Writer
            try (BufferedWriter writer = Files.newBufferedWriter(textFile, StandardCharsets.UTF_8)) {
                writer.write("Welcome to Java I/O.");
                writer.newLine();
                writer.write("BufferedWriter writes text efficiently.");
            }

            try (BufferedReader reader = Files.newBufferedReader(textFile, StandardCharsets.UTF_8)) {
                String line;
                System.out.println("Reading text file:");
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }

            // Byte I/O: suitable for binary data such as images and PDFs
            byte[] bytes = {10, 20, 30, 40, 50};
            try (OutputStream output = new FileOutputStream(binaryFile.toFile())) {
                output.write(bytes);
            }

            try (InputStream input = new FileInputStream(binaryFile.toFile())) {
                int value;
                System.out.print("Binary bytes: ");
                while ((value = input.read()) != -1) {
                    System.out.print(value + " ");
                }
                System.out.println();
            }

            // Copy a file using the NIO Files utility
            Files.copy(textFile, copyFile, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Copied file to: " + copyFile.toAbsolutePath());
            System.out.println("Demo files are in: " + folder.toAbsolutePath());

        } catch (IOException ex) {
            System.out.println("I/O error: " + ex.getMessage());
        }
    }
}
