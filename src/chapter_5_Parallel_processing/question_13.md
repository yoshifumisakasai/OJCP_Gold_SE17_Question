
設問13

次のコードをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


□コード1

```

public class Singleton {
	private static Singleton instance;
	
	private int value;

	private Singleton() {
     value = 100;
	}


	public static Singleton getInstance() {

		if (instance == null) {
			synchronized (Singleton.class) {
				if (instance == null) {
					instance = new Singleton();
				}
			}
		}
		return instance;
	}
	
	public int getValue(){
	
	 return value;
	}

}
```



□コード2

```
public class Main{

 public static void main(String[] args){
 
  Runnable task = () ->{
  
   Singleton s = Singleton.getInstance();
   if(s.getValue() != 100){
   
    System.out.println("Uninitialized: " + s.getValue());
   
   }
  
  
  };
  for(int i=0; i <10; i++)new Thread(task).start();
 
 }


}

```


A. このプログラムはスレッドセーフであり、常に正常に動作する。出力に「Uninitialized:...」が表示されることはない。


B. volatileが付いていないため、まれにvalueが初期化される前に他のスレッドがinstanceにアクセスし、Uninitialized: 0が表示される可能性がある


C. synchronizedブロックを使っているため、すべてのスレッドがnew Singleton()の完了を待ち、初期化されないことはない


D. instanceをvolatileにすると、パフォーマンスが著しく低下するため推奨されない


#volatile＋ダブルチェックロッキング） 

① volatile により「インスタンスの構築完了」が他スレッドに確実に見える  
`volatile Singleton instance;`  
**volatile がないと「未初期化の value が見える」可能性がある**  

volatile は 書き込み → 読み込み の happens-before を保証する。  
(※happens-before が成立しない＝「他スレッドの変更が見える保証がない」状態)  

つまり：  

new Singleton() の コンストラクタ実行が完了してから、instance が他スレッドに公開される  

これにより、未初期化の value（0）が見える可能性は消える。  
**volatile により コンストラクタ完了前の instance が見えることはない**  

#スレッドセーフ  
スレッドセーフとは「複数のスレッドが同時にアクセスしても、データが壊れず、結果が常に正しくなる状態」のこと。  


#DCL（Double-Checked Locking）
「Singleton を高速かつスレッドセーフに初期化するための最適化パターン」 のこと。  
**インスタンスを必要になるまで作らず、かつ複数スレッドが同時にアクセスしても安全にするためのテクニック**  


〇典型的なコード例：

```
if (instance == null) {                // ① ロック前のチェック
    synchronized (Singleton.class) {   // ② ロック
        if (instance == null) {        // ③ ロック後のチェック
            instance = new Singleton(); // ④ 初期化
        }
    }
}
return instance;
```




#⚠ しかし、DCL は volatile がないとなぜ壊れるのか？  
new Singleton() は 3ステップで行われる：

1.メモリ確保  

2.コンストラクタ実行  

3.参照を instance に書き込む  

**Java の再順序化により、2 → 3 の順番が入れ替わる可能性がある**  

つまり：
**instance に「未完成のオブジェクト」が書き込まれる、他スレッドがそれを読んでしまう**  



#volatile を付けると完全に解決する
volatile は以下を保証する：

・書き込み → 読み込みの happens-before  
・再順序化の禁止（特に StoreLoad バリア）  

つまり：
**コンストラクタが完全に終わるまでinstance が他スレッドに見えない**  
