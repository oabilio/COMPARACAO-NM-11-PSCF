public class Modelo11 {
    public static void main(String[] args) {
        int numThreads = 1000;
        Thread[] threads = new Thread[numThreads];

        long inicio = System.currentTimeMillis();

        for (int i = 0; i < numThreads; i++) {
            final int threadId = i + 1;

            threads[i] = new Thread(() -> {
                System.out.println("Thread " + threadId + " executando");

                long soma = 0;
                for (int j = 0; j < 1_000_000; j++) {
                    soma += j;
                }

                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });

            threads[i].start();
        }

        for (int i = 0; i < numThreads; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long fim = System.currentTimeMillis();
        System.out.println("Tempo total 1:1: " + (fim - inicio) + " ms");
    }
}