設問12


次のコードをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
public class Sample {

 private static boolean ready = false;
 private static int number = 0;
 
 public static void main(String[] args) throws InterruptedException {
 
  Thread reader = new Thread(() -> {
   
   while(!ready) {
    // do something
   
   }
   System.out.println("number = " + number);
  });
 
 Thread writer = new Thread(() -> {
 
  number = 42;
  ready = true;
 });
 
 reader.start();
 writer.start();
 }


}
```


A. 「number = 42」と表示され、プログラムは常に終了する


B. 「number = 0」と表示され、プログラムは常に終了する


C. 「number = 42」または「number = 0」と表示され、プログラムは常に終了しない


D. 「number = 42」または「number = 0」と表示され、プログラムは終了しないこともある


E. コンパイルエラーが発生する


F. 実行時に例外がスローされる


#（Java メモリモデルの本質）  
このコードは ready と number がどちらも volatile ではないため、  
reader スレッドが writer の変更を見えない（可視性が保証されない）可能性がある。  

その結果：

ready = true が reader に見えない → while(!ready) が 永久ループ

つまり プログラムが終了しないことがある

さらに、もしたまたま可視化された場合でも：

number = 42 が見える保証はない→ number = 0 が表示される可能性もある  



#Java メモリモデルのポイント
・volatile なし → 可視性が保証されない  

・synchronized なし → happens-before が成立しない  
※happens-before が成立しない＝「他スレッドの変更が見える保証がない」状態。  


#スレッドセーフを保証する仕組み（Java）
**スレッドセーフとは「複数のスレッドが同時にアクセスしても、データが壊れず、結果が常に正しくなる状態」のこと**  

■Java では以下の仕組みでスレッドセーフを実現する：  

① synchronized　　
・ロックを使って排他制御  
・可視性も保証される（happens-before）  

② volatile　　
・可視性の保証　　
・再順序化の禁止　　
※ただし排他はしない（atomicity はない）　　

③ Atomic クラス（AtomicInteger など）
CAS によるロックフリーの原子的操作

④ Concurrent パッケージ
ConcurrentHashMap

CopyOnWriteArrayList
など、内部でスレッドセーフに設計されている

⑤ 不変オブジェクト（Immutable）　　
String や自作の Immutable クラス　　
状態が変わらないので競合が起きない　　


#volatile は以下を保証する：

・書き込み → 読み込みの happens-before  

・再順序化の禁止（特に StoreLoad バリア）  

つまり：
**コンストラクタが完全に終わるまで、instance が他スレッドに見えない**  

