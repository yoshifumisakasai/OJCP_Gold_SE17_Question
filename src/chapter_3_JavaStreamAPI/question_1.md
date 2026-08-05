設問1

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Optional;

public class Ex1 {

 public static void main(String[] args) {
  Optional<String> sample = Optional.of(null);
  System.out.println(sample);
 }
}

```


A. 「null」と表示される


B. 「empty」と表示される


C. 「Optional.empty」と表示される


D. 実行時に例外がスローされる


E. コンパイルエラーが発生する



#Optional.of(null) 
絶対に null を許容しないため、実行時に NullPointerException（NPE）が発生  

□詳細解説（Java SE17 試験で超重要）
`Optional.of(T value)`  
**value が null の場合は即 NPE**  
「絶対に null ではない値」を包むためのメソッド  



`Optional.ofNullable(T value)`  
value が null → Optional.empty
value が非 null → Optional.of(value)

□今回のコード

```
Optional<String> sample = Optional.of(null);
System.out.println(sample);
```

・Optional.of(null) の時点で NPE が発生してプログラムは止まる  

・System.out.println(sample) まで到達しない  
