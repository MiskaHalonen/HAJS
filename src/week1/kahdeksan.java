package week1;

public class kahdeksan {

    static int saielaskuri = 0;
    static final int MAKSIMI = 200;

    static class Saie extends Thread {

        public Saie(String nimi) {
            super(nimi);
        }

        private void nuku() {
            try {
                int aika = 1000 + (int) (Math.random() * 2000);
                Thread.sleep(aika);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        @Override
        public void run() {
            System.out.println(getName() + " aloitti");
            nuku();
            System.out.println(getName() + " heräsi");

            synchronized (kahdeksan.class) {
                if (saielaskuri + 2 <= MAKSIMI) {
                    saielaskuri += 2;
                    Saie lapsi1 = new Saie(getName() + "-1");
                    Saie lapsi2 = new Saie(getName() + "-2");
                    lapsi1.start();
                    lapsi2.start();
                    System.out.println("Perustettu säikeet: " + saielaskuri);
                } else {
                    System.out.println(getName() + " ei perusta uusia säikeitä, raja saavutettu");
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        synchronized (kahdeksan.class) {
            saielaskuri = 2;
        }

        int aika = 1000 + (int) (Math.random() * 2000);
        Thread.sleep(aika);
        Saie saie1 = new Saie("Saie-1");
        saie1.start();

        aika = 1000 + (int) (Math.random() * 2000);
        Thread.sleep(aika);
        Saie saie2 = new Saie("Saie-2");
        saie2.start();
    }
}
