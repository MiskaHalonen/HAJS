package week1;

public class kuusi {

    static class Saie implements Runnable {
        private String nimi;

        public Saie(String nimi) {
            this.nimi = nimi;
        }

        @Override
        public void run() {
            int luku = (int) (Math.random() * 10);
            System.out.println(nimi + " arpoi luvun: " + luku);
        }
    }

    public static void main(String[] args) {
        Thread thread1 = new Thread(new Saie("Saie-1"));
        Thread thread2 = new Thread(new Saie("Saie-2"));

        thread1.start();
        thread2.start();
    }
}