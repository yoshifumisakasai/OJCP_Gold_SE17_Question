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

`ロックではなく、CPU が提供する “原子的な比較＋更新” を使う`  
