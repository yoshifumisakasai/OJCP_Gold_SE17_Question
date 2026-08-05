設問18


java.util.concurrent.ScheduledExectorServiceインタフェースを使用し、複数のスレッドをプールしながら効率よくマルチスレッドによる処理を実行したい。使用するメソッドとして正しいものを選べ（１つ）


A. ScheduledExecutorServiceのnewThreadPoolメソッド


B. ScheduledExecutorServiceのnewScheduledThreadPoolメソッド


C. ExecutorsのnewThreadPoolメソッド


D. ExecutorsのnewScheduledThreadPoolメソッド



#ポイント

ScheduledExecutorService を使って 複数スレッドをプールしながら、スケジューリング（遅延実行・定期実行）を行う  

`Executors.newScheduledThreadPool(int nThreads)`  
*ScheduledExecutorService を生成するための Factory メソッド*  

**ScheduledExecutorService自体はインタフェースなので、そこに「new〜」のようなインスタンス生成メソッドは存在しない。**  



□コード例

```
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {

        // ★ 3スレッドを持つ ScheduledExecutorService を作成
        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(3);

        // ★ 実行したいタスク
        Runnable task = () -> {
            System.out.println("実行: " + System.currentTimeMillis());
        };

        // ★ 初回 2秒後、以降は 5秒間隔で定期実行
        scheduler.scheduleAtFixedRate(task, 2, 5, TimeUnit.SECONDS);

        // ※必要に応じて終了処理
        // scheduler.shutdown();
    }
}
```

□✔ newScheduledThreadPool(3)  
**ScheduledThreadPoolExecutor を生成する Factory メソッド**
コアスレッド数 = 3  
