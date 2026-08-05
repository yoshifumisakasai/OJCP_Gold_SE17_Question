設問27

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Sample{
 public static void main(String[] args){
  List<String> list = Arrays.asList("banana", "apple", "orange");
  Stream<String> stream = list.stream();
  stream.filter(str -> str.length() > 5 ).peek(str -> System.out.print(str+ " ")).map(str -> str.toUpperCase()).peek(str -> System.out.print(str + " ")).forEach(System.out::print);
 
 }


}

```


A. 「banana orange BANANA ORANGE BANANA ORANGE」と表示される

B. 「banana orange BANANA APPLE ORANGE BANANA APPLE」と表示される

C. 「banana BANANA orange ORANGE」と表示される

D. 「banana BANANA BANANAorange ORANGE ORANGE」と表示される

E. コンパイルエラーが発生する




#ポイント


**map：入力値 → 変換した値を返す（純粋関数）**  
**peek：入力値 → そのまま返す（副作用だけ実行）**  

□ 両者の決定的な違い（仕様レベル）
1. 戻り値の型が違う
✔ map
`<R> Stream<R> map(Function<? super T, ? extends R> mapper)`  
**mapper は R を返す必要がある**  
ストリームの型が T → R に変わる  



✔ peek
`Stream<T> peek(Consumer<? super T> action)`  
**Consumer は void を返す**  
ストリームの型は T のまま  
