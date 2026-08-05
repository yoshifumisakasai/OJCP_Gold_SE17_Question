設問3


次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Optional;


public class Sample {

 public static void main(String[] args){
 
  Optional<String> sample = Optional.of("A");
  System.out.println(sample.orElse("B"));
 }

}

```


A. 「A」と表示される

B. 「B」と表示される

C. 「Optional.empty」と表示される

D. 実行時に例外がスローされる

E. コンパイルエラーが発生する



#orElse仕様について
Optional.of("A") は中身が "A" の Optional を生成する  
orElse("B") は 中身が存在する場合はその値を返す  

```
Optional<String> sample = Optional.of("A");  
System.out.println(sample.orElse("B"));  
```

**Optional.of("A")**  
null を許容しない
中身は "A"


**sample.orElse("B")**  
Optional に値がある → その値を返す  
Optional が empty → "B" を返す  

今回は値があるので "A" が返る  

