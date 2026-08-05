設問5


Optionalクラスを利用している。Optionalが何らかの結果を待っているとき、その値を取り出さずに処理するためのメソッドとして、正しいものを選べ（１つ）


A. isPresentメソッド

B. ifPresentメソッド

C. presentメソッド

D. executeメソッド


#ifPresent
Optional が値を持っているときに その値を取り出さずに処理だけ行うメソッドは「ifPresent」  

`Optional.ifPresent(Consumer<? super T> action)`   
□コード例
`sample.ifPresent(x -> System.out.println("値あり: " + x));`  

**Optional に値がある → その値を使って処理を実行**  
**Optional が empty → 何もしない**  
**値を返さない（void）**
