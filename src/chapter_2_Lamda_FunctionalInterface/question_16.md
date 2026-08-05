設問16


次のコードのうち、正しく記述されているものを選べ（１つ）


A. BiPredicate<Integer, Integer> p = (a, b) -> a + b;


B. BiPredicate<Integer, Integer> p = (a, b) -> a == b;



C. BiPredicate<Integer, Integer> p = (a) -> a > 0;



D. BiPredicate<Integer, Integer> p = (a) -> a == 0;


#ポイント
BiPredicate は 2 つの引数を受け取り、boolean を返す 関数型インタフェース  
抽象メソッドは boolean test(T t, U u)  

