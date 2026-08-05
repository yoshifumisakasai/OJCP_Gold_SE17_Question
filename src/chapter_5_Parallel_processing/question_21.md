設問21


RunnableとCallableの特徴として、正しいものを選べ（2つ）


A. Runnableは戻り値を戻せない


B. Runnableは任意の戻り値を戻せる


C. Callableは戻り値を戻せない


D. Callableは任意の戻り値戻せる



#1. Runnable（戻り値なし / 例外を投げられない）

□コード例(Runnable)  

(特徴)  
・**void run() → 戻り値なし**  
・**チェック例外を投げられない**  
・Thread や ExecutorService で使える  

```
public class RunnableExample {
    public static void main(String[] args) throws Exception {

        Runnable task = () -> {
            System.out.println("Runnable: 処理中...");
            // 戻り値は返せない（void）
        };

        Thread thread = new Thread(task);
        thread.start();
        thread.join();

        System.out.println("Runnable: 完了");
    }
}


```



#2. Callable（戻り値あり / 例外を投げられる）

(特徴)  
・V call() → 任意の型を返せる  
・チェック例外を投げられる  
・ExecutorService の submit() で Future を受け取れる  


□コード例(Callable)  


```

import java.util.concurrent.*;

public class CallableExample {
    public static void main(String[] args) throws Exception {

        Callable<Integer> task = () -> {
            System.out.println("Callable: 計算中...");
            Thread.sleep(300);
            return 42;  // ★任意の型を返せる
        };

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Integer> future = executor.submit(task);

        Integer result = future.get(); // ★戻り値を受け取れる
        System.out.println("Callable: 結果 = " + result);

        executor.shutdown();
    }
}

```
