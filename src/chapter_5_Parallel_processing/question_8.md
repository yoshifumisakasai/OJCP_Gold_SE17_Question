設問8


次のコードをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
public class Sample{

 public static void main(String[] args) throws InterruptedException{
 
  Thread worker = new Thread ( () -> {
  
   System.out.println("1: worker start");
   try {
    Thread.sleep(500);
  
   } catch(InterruptedException e){}
   System.out.println("2:worker end");
  });
  
  worker.start();
  System.out.println("3: main before join");
  worker.join();
  System.out.println("4: main after join");
 
 }
}

```


A. 1: worker start
   3: main before join
   2: worker end
   4: main after join

B. 1: worker start
   2: worker end
   3: main before join
   4: main after join

C. 3: main before join
   1: worker start
   4: main after join
   2: worker end
   
D. 3: main before join
   4: main after join
   1: worker start
   2: worker end


#✅ 実行順の確定
1. worker.start()  
worker スレッドが起動し、まず "1: worker start" を出力  


2. メインスレッドはすぐに"3: main before join" を出力。  
worker は Thread.sleep(500) で 0.5 秒休む。  


3. メインスレッドは worker.join() により、worker が終わるまで 必ず待機する。  


4. worker が "2: worker end" を出力して終了。  


5. join() が返り、メインスレッドが"4: main after join" を出力。  

