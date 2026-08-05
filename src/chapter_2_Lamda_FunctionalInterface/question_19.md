設問19

次のコードのうち、正しく記述されているものを選べ（１つ）


A.  BiFunction<Integer, Integer, String> test = (a, b) -> a + b;


B.  BiFunction<Integer, Integer, String> test = (a, b) -> Integer.toString(a + b);


C.  BiFunction<Integer, String> test = (a, b) -> a + b;


D.  BiFunction<Integer, String> test = (a, b) -> Integer.toString(a + b);



#BiFunctionインタフェース  
`インタフェースBiFunction<T,U,R>`  
BiFunction は 2 つの引数を受け取り、戻り値を返す 関数型インタフェース  
抽象メソッドは R apply(T t, U u)  

今回の型は：
T = Integer

U = Integer

R = String

つまり 戻り値は String でなければならない。