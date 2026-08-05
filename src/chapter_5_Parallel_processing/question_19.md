設問19


Runnableインタフェースを使って、マルチスレッドによる処理を実行している。java.util.concurrent.Futureのgetメソッドは、スレッドが終了した時点で何を受け取るか。正しいものを選べ（１つ）


A. int型の整数


B. boolean型の真偽値


C. java.util.concurrent.Result型の列挙定数


D. null



# なぜ Future.get() は null を返すのか

ポイントは Runnable を使っている という点  

✔ Runnable の run() は 戻り値なし（void）  

`void run();`  
Runnable は 結果を返さないタスク を表すインタフェース。  

`ExecutorService.submit(Runnable) の戻り値は Future<?>`  
Runnable を submit した場合、Future.get() が返す値は 常に null と仕様で決まっている。  




#📌 補足：Callable なら値を返せる
もし値を返したいなら Runnable ではなく Callable<T> を使う。  


□コード例  

```
Callable<Integer> c = () -> 10;
Future<Integer> f = exec.submit(c);
System.out.println(f.get()); // 10
```
