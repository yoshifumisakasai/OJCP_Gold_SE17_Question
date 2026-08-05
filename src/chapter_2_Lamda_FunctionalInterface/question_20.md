設問20


java.util.function.UnaryOperatorインタフェースに定義されている抽象メソッドとして、正しいものを選べ（１つ）


A. execute


B. do


C. get


D. apply



#UnaryOperatorインタフェース  

UnaryOperator<T> は Function<T, T> の特化版  
つまり抽象メソッドは Function と同じく R apply(T t)  

※ただし UnaryOperator は T → T（同じ型） に限定されている  

