
import java.io.*;

public class FileInput {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("in.jpg");
             FileOutputStream fos = new FileOutputStream("out.jpg")) {

            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            System.out.println("Copy completed.");

        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

