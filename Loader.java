public class Loader implements Runnable {

    private String message;

    public Loader(String message) {
        this.message = message;
    }

    @Override
    public void run() {
        try {
            System.out.print(message);
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.print(".");
            }
            System.out.println();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}


