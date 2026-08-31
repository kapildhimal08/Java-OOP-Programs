
import java.io.*;

public class RandomAccessFileDemo {

    public static void main(String[] args) {
        try {
            RandomAccessFile raf = new RandomAccessFile("c:test.txt", "rw");
            raf.writeUTF("Hello World");
            raf.seek(0);
            System.out.println("" + raf.readLine());
            raf.seek(0);
            raf.writeUTF("this ia an example\n Hello World");
            raf.seek(0);
            System.out.println("" + raf.readLine());

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
