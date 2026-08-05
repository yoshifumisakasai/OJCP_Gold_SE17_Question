設問8


次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Optional;


public class Test2 {

 public static void main(String[] args){
 
  Optional<Integer> a = Optional.of(100);
  Optional<Integer> b = a.map(price -> calc(price, 3));
  System.out.println(b.get());
 }

private static Optional<Integer> calc(int price, int qty){
 if ( qty < 0){
 
  return Optional.empty();
 }
return Optional.of(price * qty);

}
}

```


A. 「300」と表示される

B. 「empty」と表示される

C. コンパイルエラーが発生する

D. 実行時に例外がスローされる
