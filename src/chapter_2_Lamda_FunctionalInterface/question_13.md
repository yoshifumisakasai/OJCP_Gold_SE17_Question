設問13

次のコードのうち、正しく記述されているものを選べ（１つ）

A. BiConsumer<Integer, Integer> test = (a, b) -> a + b;


B. BiConsumer<Integer, Integer> test = (a, b) -> System.out.println(a + b);


C. BiConsumer<Integer, Integer> test = (a) -> a * 2;


D. BiConsumer<Integer, Integer> test = (a) -> System.out.println(a * 2);



#BiConsumer仕様

BiConsumer は 2 つの引数を受け取り、処理するだけ（戻り値なし） の関数型インタフェース  
抽象メソッドは void accept(T t, U u)  

