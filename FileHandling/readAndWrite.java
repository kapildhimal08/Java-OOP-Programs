import java.io.*;

public class readAndWrite {
    public static void main(String[] args) {
        try {
            // 1. create a file
            File file = new File("student.txt");
            file.createNewFile();
            System.out.println("File created successfully");

            // 2.write a file
            FileWriter writer = new FileWriter(file);
            writer.write("Hello, this is a java program");
            writer.close();
            System.out.println("Test written successfully");

            // 3.read text from the file
            FileReader reader = new FileReader(file);
            BufferedReader br = new BufferedReader(reader);

            String s;
            System.out.println("Content of the file");
            while ((s = br.readLine()) != null) {
                System.out.println(s);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("An error occured");
            e.printStackTrace();
        }
    }
}