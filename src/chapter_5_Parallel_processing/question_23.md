設問23


複数のスレッドの終了を待って処理する同期化処理を実現したい。使用するクラスあるいはインタフェースとして、正しいものを選べ（１つ）



A. CyclicBarrier



B. CopyOnWriteArrayList



C. ExecutorService


D. ScheduledExecutorService



#CyclicBarrier
複数のスレッドが “同じ地点” に到達するまで待ち合わせし、全員揃った瞬間に barrierAction を実行する仕組み。  


```
スレッドA ----> await() ----\
                              \
スレッドB ----> await() ------> 3つ揃う → barrierAction 実行
                              /
スレッドC ----> await() ----/
```

□コード例

```
import java.util.concurrent.*;

public class CyclicBarrierExample {

    public static void main(String[] args) {

        // 3つのスレッドが揃ったら実行される処理
        Runnable barrierAction = () -> {
            System.out.println("★ 全スレッドが到達しました！ barrierAction 実行");
        };

        // 待ち合わせ人数 = 3
        CyclicBarrier barrier = new CyclicBarrier(3, barrierAction);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 3; i++) {
            final int id = i;
            executor.submit(() -> {
                try {
                    System.out.println("スレッド" + id + "：処理中...");
                    Thread.sleep(500 * id); // それぞれ違う時間で到達

                    System.out.println("スレッド" + id + "：await() 到達");
                    barrier.await(); // ★ここで待ち合わせ

                    System.out.println("スレッド" + id + "：再開！");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();
    }
}


```
