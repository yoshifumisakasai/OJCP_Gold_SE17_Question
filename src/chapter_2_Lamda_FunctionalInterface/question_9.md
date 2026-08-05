設問9


次のコードのうち、正しく記述されているものを選べ（１つ）


A. Supplier<String> s = (str) -> System.out.println(str);
   s.get("test");
   
   
B. Supplier<String> s = (str) -> "test" + str;
   System.out.println(s.get());
   
   
C. Supplier<String> s = () -> "test";
   System.out.println(s.get());
   

D. Supplier<String> s = () -> "test";
   System.out.println(s.apply());
   
   
#ポイント
**Supplier は 引数なしで値を返す get() を持つ関数型インタフェース**  


   