
設問3
次のコードをコンパイル、実行したときの結果として正しいものを１つ選べ 



□コード1

```
class BankAccount {

 private int balance = 0;
 
 public void deposit(int amount){
 
  balance = balance + amount;
 }


public int getBalance(){

 retunr balance;
}

}

```



□コード2

```

 public class Main {
	public static void main(String[] args) throws InterruptedException {
	
	BankAccount account = new BankAccount();
		
		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				account.deposit(1);
			}
		});

		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				account.deposit(1);
			}
		});

		t1.start();
		t2.start();

		t1.join();
		t2.join();
		
		System.out.println("最終残高: " + account.getBalance());
	}
}  

```

A. 常に「最終残高：2000」と表示される


B. まれに「最終残高：0」と表示される



C. 「最終残高：」に続く値は1000～2000の間の値になる



D. コンパイルエラーになる




#ポイント

**このコードは 同期なしで 「2」スレッドが同じフィールド balance を更新するため、競合状態（race condition）が発生する**  
