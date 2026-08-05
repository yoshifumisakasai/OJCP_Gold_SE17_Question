設問11


ReentrantLockに関する次の記述のうち、正しいものを選べ（１つ）


A. ReentrantLockは一度ロックを取得したら、同じスレッドでも再取得できない。再取得を試みるとIllegalStateExceptionが発生する


B. ReentrantLockのtryLockメソッドは、ロックを取得できるかどうかを試し、取れなければすぐにfalseを返す。引数を指定すれば、一定時間だけ待機して諦めることもできる


C. ReentrantLockのtryLockメソッドは、ロックを必ず取得できるまで待機する点で、synchronizedと同じ動作をする。


D. ReentrantLockを使用する場合、ロックの解放は自動的に行われるため、finallyブロックで明示的に解除する必要はない。


#ポイント(ReentrantLockの特徴）  
・ReentrantLock は名前の通り 再入可能（reentrant）　　
・同じスレッドが同じロックを複数回取得できるし、例外も発生しない　　


・tryLock() → 即時にロック取得を試し、取れなければ false  
・tryLock(long time, TimeUnit unit) → 指定時間だけ待って、取得できなければ false  


・synchronized と違い、ReentrantLock は 自動解放されない。  
・必ず finally で unlock() を呼ぶ必要がある。  