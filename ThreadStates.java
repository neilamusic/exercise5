public class ThreadStates {

    public static void main(String[] args) throws InterruptedException {

        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        System.out.println("After creation: " + sleeper.getState());

        sleeper.start();

        System.out.println("After start(): " + sleeper.getState());

        Thread.sleep(500);
        System.out.println("While sleeping: " + sleeper.getState()); //child thread enters

        sleeper.join();
        System.out.println("After completion: " + sleeper.getState()); //file complete
    }
}