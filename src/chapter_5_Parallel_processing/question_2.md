設問2



マルチスレッドで並列処理をするための記述として、正しいものを選べ（２つ）


A. Threadクラスを継承したクラスを作り、runメソッドをオーバーライドする


B. Threadクラスを継承したクラスを作り、startメソッドをオーバーライドする


C. Runnableインタフェースを実現したクラスを作り、runメソッドを実装する


D. Runnableインタフェースを実現したクラスを作り、startメソッドを実装する



#ポイント

**Thread を継承して run() をオーバーライド → OK**  

**Runnable を実装して run() を実装 → OK**  

**start() をオーバーライドしたり実装したりする → NG**  


#run()とstart()の違い
**run()**  
  単なるメソッド呼び出し  
  run() を直接呼ぶと 現在のスレッドで実行される   
  並列処理にはならない  


**start()**
  JVM に「新しいスレッドを作れ」と依頼する特別なメソッド  
  start() を呼ぶと OS のスレッドが作られ、JVM が run() を別スレッドで呼び出す  




A. Thread を継承して run() をオーバーライド
これは 正しい。
Thread の run() をオーバーライドし、start() を呼べば新しいスレッドが動く。


□スレッド本体  

```
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("run in new thread");
    }
}
```


□スレッド呼び出し  

```
MyThread t = new MyThread();
t.start();
```




B. Thread を継承して start() をオーバーライド
これは 誤り。
start() はスレッドを起動するための 非常に重要なメソッドで、オーバーライドするべきではない（仕様でも推奨されていない）


C.  Runnable を実装して run() を実装
これも 正しい。
Runnable は「スレッドで実行したい処理」を表すインタフェース。Thread に渡して使うのが正しい使い方。


□Runnableインタフェース  
 
```
public interface Runnable {
    void run();
}

```

□実装クラス  

```
class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("task running");
    }
}
```


□Runnable を Thread に渡す  

```
MyTask task = new MyTask();
Thread t = new Thread(task);
t.start();
```



D. Runnable を実装して start() を実装
Runnable に start() は存在しない。インタフェースにないメソッドを実装するのは誤り。



#理解ポイント

〇疑問点：  
**run()をコールして、その中で更にstart()呼び出しているから、ただstart()呼んでいるのと変わらないように思う。どういうことか？**  
**run() の中で start() を呼んでいても、「run() を直接呼んだ時点で」すでに別スレッドは作られない。**

理由）
  
```
start() を呼ぶのは “現在のスレッド” 　　
run() を直接呼んだ時点で “新しいスレッドを作る権限” がない。　　
```