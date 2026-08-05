設問20

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）



```
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {

 public static void main(String[] args){
 
  List<String> list = Arrays.asList("B","A","D","C");
  Optional<String> result = list.stream().max((a,b) -> a.compareTo(b));
  result.ifPresent(System.out::println);
 
 }

}

```


A. 「A」と表示される


B. 「B」と表示される


C. 「D」と表示される


D. コンパイルエラーが発生する


E. 実行時に例外がスローされる


#max
**辞書順で最大の要素（＝最も後ろの文字） を max() で取得する**  


