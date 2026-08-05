設問16


java.util.concurrent.ScheduledExectorServiceインタフェースを使って処理を定期的に実行したい。使用するメソッドとして正しいものを選べ（１つ）


A. scheduleメソッド


B. scheduleAtFixedRateメソッド


C. repeatメソッド


D. scheduleAtLoopメソッド



#scheduleAtFixedRate のコード例  

□コード

```
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {

        // 2スレッドのスケジューラを作成
        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(2);

        // 定期実行タスク
        Runnable task = () -> {
            System.out.println("実行時刻: " + System.currentTimeMillis());
        };

        // 初回実行 1秒後、以降は 3秒間隔で実行
        scheduler.scheduleAtFixedRate(task, 1, 3, TimeUnit.SECONDS);

        // ※このままだとプログラムは終了しないので必要に応じて shutdown を呼ぶ
        // scheduler.shutdown();
    }
}

```