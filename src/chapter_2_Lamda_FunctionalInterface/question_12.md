設問12


次のコードのうち、正しく記述されているものを選べ（１つ）


A. Consumer<String> c = x -> System.out.println(x);
   c.accept("hello");
   
   
B. Consumer<String> c = x -> "Hello, " + x;
   System.out.println(c.accept("test"));
   
   
C. Consumer<String> c = () -> "Hello, test";
   System.out.println(c.accept());
   
   
D. Consumer<String> c = () -> System.out.println("test");
   c.accept();
   
   
#ポイント
Consumer は 引数を受け取り、処理するだけ（戻り値なし）    
抽象メソッドは void accept(T t)  
