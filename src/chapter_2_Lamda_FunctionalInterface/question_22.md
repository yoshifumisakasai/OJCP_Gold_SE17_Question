設問22


次のコードのうち、正しく記述されているものを選べ（１つ）


A. BinaryOperator op = (a, b) -> a + b;


B. BinaryOperator<Integer> op = (a, b) -> a + b;


C. BinaryOperator<Integer, Integer> op = (a, b) -> a + b;


D. BinaryOperator<Integer, Integer, Integer> op = (a, b) -> a + b;
 

#インタフェースBinaryOperator<T>
BinaryOperator<T> は Function<T,T> の特化版であり、

・**引数 2 つ（同じ型 T）**    
・**戻り値も同じ型 T**    

という制約を持つ。型パラメータは 1 つ（T）  
