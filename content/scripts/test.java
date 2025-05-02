import java.io.*;

public class Test {
    public static void main(String[] args) {
        String data = "secret information";
        try (FileWriter writer = new FileWriter("output.txt")) {
            writer.write(data);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}