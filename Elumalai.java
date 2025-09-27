1 Livelock:
class Worker {
    private String name;
    private boolean active;

    public Worker(String name, boolean active) {
        this.name = name;
        this.active = active;
    }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public void work(Worker otherWorker) {
        while (active) {
            if (otherWorker.isActive()) {
                System.out.println(name + " : Giving chance to " + otherWorker.name);
                active = false;   // Keeps switching → Livelock
                continue;
            }
            System.out.println(name + " : Working...");
            break;
        }
    }
}

public class LivelockDemo {
    public static void main(String[] args) {
        // Print Student Info
        System.out.println("Name: Elumalai M");
        System.out.println("Register No: 2117240070083");
        System.out.println("---- Livelock Simulation ----");

        Worker w1 = new Worker("Worker-1", true);
        Worker w2 = new Worker("Worker-2", true);

        new Thread(() -> w1.work(w2)).start();
        new Thread(() -> w2.work(w1)).start();
    }
}

2. Starvation:
public class StarvationDemo {
    public static void main(String[] args) {
        // Print Student Info
        System.out.println("Name: Elumalai M");
        System.out.println("Register No: 2117240070083");
        System.out.println("---- Starvation Simulation ----");

        Runnable task = () -> {
            for (int i = 0; i < 3; i++) {
                System.out.println(Thread.currentThread().getName() + " is running");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        };

        Thread high1 = new Thread(task, "High-1");
        Thread high2 = new Thread(task, "High-2");
        Thread low   = new Thread(task, "Low");

        high1.setPriority(Thread.MAX_PRIORITY);
        high2.setPriority(Thread.MAX_PRIORITY);
        low.setPriority(Thread.MIN_PRIORITY);

        high1.start();
        high2.start();
        low.start();
    }
}
