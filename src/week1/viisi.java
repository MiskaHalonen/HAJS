package week1;

public class viisi {

    static class Threads extends Thread {
        public Threads(String nimi) {
            super(nimi);
        }

        @Override
        public void run() {
            int luku = (int) (Math.random() * 10);
            System.out.println(getName() + " arpoi luvun: " + luku);
        }
    }

    public static void main(String[] args) {
        Threads thread1 = new Threads("Saie-1");
        Threads thread2 = new Threads("Saie-2");

        thread1.start();
        thread2.start();
    }
}
