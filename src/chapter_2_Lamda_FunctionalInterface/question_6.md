設問6


java.util.functionパッケージに属する関数型インタフェースで、引数を受け取らず、結果を戻すためのものを選べ（１つ）


A. Consumer


B. Function


C. Supplier


D. Predicate



#各インタフェースの仕様
・Consumer  
抽象メソッド：void accept(T t)  
引数あり、戻り値なし  


・Function  
抽象メソッド：R apply(T t)  
引数あり、戻り値あり  


・Supplier　　
抽象メソッド：T get()　　
引数なし、戻り値あり　　


・Predicate　　
抽象メソッド：boolean test(T t)　　
引数あり、戻り値は boolean　　