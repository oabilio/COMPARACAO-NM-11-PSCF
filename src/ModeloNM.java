import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ModeloNM {
    public static void main(String[] args) {
        int numTarefas = 1000;
        int numThreadsSistema = 10;

        ExecutorService pool = Executors.newFixedThreadPool(numThreadsSistema);

        long inicio = System.currentTimeMillis();

        for (int i = 1; i <= numTarefas; i++) {
            int threadId = i;
            pool.execute(() -> {
                System.out.println("Tarefa " + threadId + " executando");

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
        }

        pool.shutdown();

        while (!pool.isTerminated()) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        long fim = System.currentTimeMillis();
        System.out.println("Tempo total N:M: " + (fim - inicio) + " ms");
    }
}
