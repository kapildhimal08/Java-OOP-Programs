public class MultiProgram extends Thread {

    @Override
    public void run() {
        
        System.out.println("Thread is running");
    }

    public static void main(String args[]) {
        MultiProgram t1 = new MultiProgram();
        t1.start();
    }
}