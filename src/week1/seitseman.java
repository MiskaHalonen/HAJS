package week1;

public class seitseman {

    static class Saie extends Thread {
        private int sukupolvi;

        public Saie(String nimi, int sukupolvi) {
            super(nimi);
            this.sukupolvi = sukupolvi;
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
            System.out.println(getName() + " aloitti (sukupolvi " + sukupolvi + ")");
            nuku();
            System.out.println(getName() + " heräsi");

            if (sukupolvi < 3) {
                Saie lapsi1 = new Saie(getName() + "-1", sukupolvi + 1);
                Saie lapsi2 = new Saie(getName() + "-2", sukupolvi + 1);
                lapsi1.start();
                lapsi2.start();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int aika = 1000 + (int) (Math.random() * 2000);
        Thread.sleep(aika);
        Saie saie1 = new Saie("Saie-1", 2);
        saie1.start();

        aika = 1000 + (int) (Math.random() * 2000);
        Thread.sleep(aika);
        Saie saie2 = new Saie("Saie-2", 2);
        saie2.start();
    }
}
