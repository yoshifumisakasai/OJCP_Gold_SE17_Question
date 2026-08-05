設問9

次のコードのうち、正しく記述されているものを選べ（１つ）」


A. List.of(1,2,3).forEach(x -> System.out.println(x));

B. List.of(1,2,3).forEach(() -> System.out.println(x));

C. List.of(1,2,3).forEach(() -> retrun 100);

D. List.of(1,2,3).forEach((x) -> return x * 100);



#forEach

**forEach に渡すラムダ式は Consumer<T> であり、引数 1 つ・戻り値なし（void） の形でなければならない**  
