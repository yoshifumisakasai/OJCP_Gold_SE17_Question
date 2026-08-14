設問24


synchronizedを使わずに、フィールドの競合が発生しないようにするために用意されたクラスとメソッドとして、正しいものを選べ（１つ）


A. IntegerのaddAndGetメソッド


B. Integerのgetメソッド


C. AtomicIntegerのaddAndGetメソッド


D. AtomicIntegerのgetメソッド



#synchronized を使わずに、フィールドの競合が発生しないようにする方法

**排他制御なしで安全にインクリメントできる仕組みが必要。**  
Java にはそのための専用クラスがあり、それが AtomicInteger。  


#AtomicInteger が競合しない理由（CAS）
AtomicInteger の addAndGet() は内部で CAS（Compare-And-Swap） を使っている。

・synchronized を使わない
・ロックを使わない

■CAS（Compare-And-Swap）
**CPU が提供する “比較して一致したら書き換える” という ハードウェアレベルの原子的操作**   
`ロックではなく、CPU が提供する “原子的な比較＋更新” を使う`  

・比較＋更新が 1 つの不可分な原子操作 として CPU によって実行される。  
・他のスレッドが割り込む余地がないため、ロックなしでも安全。  
