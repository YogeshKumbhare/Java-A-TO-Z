//package Thread;
//
//import java.util.concurrent.BrokenBarrierException;
//
//public class CyclicBarrier {
//
//    public static void main(String[] args) {
//        int threads = 3;
//        // Barrier action runs when ALL threads arrive
//        CyclicBarrier barrier = new CyclicBarrier(threads, () -> {
//            System.out.println("All threads reached barrier! Merging results...");
//        });
//
//        for (int i = 0; i < threads; i++) {
//            int partition = i;
//            new Thread(() -> {
//                System.out.println("Thread " + partition + " processing...");
//                processPartition(partition);
//                try {
//                    barrier.await(); // ⏳ Wait for others to reach this point
//                } catch (InterruptedException | BrokenBarrierException e) {
//                    Thread.currentThread().interrupt();
//                }
//                // All proceed together after barrier
//                System.out.println("Thread " + partition + " continuing...");
//            }).start();
//        }
//    }
//
//    private static void processPartition(int partition) {
//    }
//}
