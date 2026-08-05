設問15

java.util.concurrent.ScheduledExectorServiceインタフェースを使って、1秒後にコンソールに「done.」と表示する遅延実行スレッドを作りたい。正しいものを選べ（１つ）


A. exec.schedule(() -> {

    System.out.println("done.");
   },1,TimeUnit.SECONDS);
   
   
B. exec.schedule(() -> {

    System.out.println("done.");
   },1000);
   
   
   
C. exec.execute(() -> {

    System.out.println("done.");
   },1,TimeUnit.SECONDS);
   
   
D. exec.execute(() -> {

    System.out.println("done.");
   },1000);
   
   
#schedule
   ScheduledExecutorService で 遅延実行（delay）したい場合に使うメソッドは schedule。  

`schedule(Runnable command, long delay, TimeUnit unit)`    
→ 指定した時間だけ遅らせて 1 回だけ実行する  


□コード例　　

```
ScheduledExecutorService exec =
        Executors.newScheduledThreadPool(1);

exec.schedule(() -> {
    System.out.println("done.");
}, 1, TimeUnit.SECONDS);
```