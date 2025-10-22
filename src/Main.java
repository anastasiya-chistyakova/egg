public class Main {
    public static void main(String[] args) {
        EggOrChicken debate = new EggOrChicken();

        Thread egg = new EggThread(debate );
        Thread chicken = new ChickenThread(debate );

        egg.start();
        chicken.start();

        try {
            egg.join();
            chicken.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Спор решён: дружба победила!");
    }
}
class EggOrChicken {
    private boolean EggTurn = true;

    public synchronized void sayEgg() {
        for (int i = 0; i < 5; i++) {
            while (!EggTurn) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Яичко");
            EggTurn = false;
            notify();
        }
    }

    public synchronized void sayChicken() {
        for (int i = 0; i < 5; i++) {
            while (EggTurn) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Курочка");
            EggTurn = true;
            notify();
        }
    }
}

class EggThread extends Thread {
    private final EggOrChicken ec;

    public EggThread(EggOrChicken ec) {
        this.ec = ec;
    }

    @Override
    public void run() {
        ec.sayEgg();
    }
}

class ChickenThread extends Thread {
    private final EggOrChicken ec;

    public ChickenThread(EggOrChicken ec) {
        this.ec = ec;
    }

    @Override
    public void run() {
        ec.sayChicken();
    }
}
