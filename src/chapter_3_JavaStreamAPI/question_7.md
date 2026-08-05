設問7

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Optional;

public class Ex7 {

 public static void main(String[] args) {
 
  Optional<String> sample = Optional.of("abcde");
  Optional<String> result = sample.map(str -> str.toUpperCase());
 
  System.out.println(sample.get());
  System.out.println(result.get());
  
 }


}

```


A. 「abcde」「abcde」と表示される


B. 「abcde」「ABCDE」と表示される


C. 「ABCDE」「abcde」と表示される


D. 「ABCDE」「ABCDE」と表示される


#理解ポイント

map は Optional の中身を変換して新しい Optional を返す。  
元の Optional（sample）は 変更されない。  


