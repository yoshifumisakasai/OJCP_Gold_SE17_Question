設問2


次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Optional;


public class OfTest {

 public static void main(String[] args){
 
  Optional<String> sample = Optional.ofNullable(null);
  System.out.println(sample.get());
 
 }

}
```


A. 「null」と表示される

B. 「Optional.empty」と表示される

C. 実行時に例外がスローされる

D. コンパイルエラーが発生する



#ofNullable  
Optional.ofNullable(null) は Optional.empty を返す**  
しかしその後に sample.get() を呼んでいるため、NoSuchElementException（実行時例外）が発生する** 


`Optional.ofNullable(null)`  
**null → Optional.empty**  
**非 null → Optional.of(value)**  

今回：
`Optional<String> sample = Optional.ofNullable(null);`  
sample = Optional.empty   


#sample.get() の仕様  
get() は 中身が存在しない場合は例外を投げる。

中身あり → 値を返す  
中身なし → NoSuchElementException  
