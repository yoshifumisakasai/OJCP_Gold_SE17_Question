設問4


次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）



```
import java.util.function.Predicate;


public class Q7 {
 public static void main(String[] args){
  int cnt = 0;
  Runnable r = () -> {
   for(cnt=0; cnt < 10; cnt++){
    System.out.println(cnt++);
   
   }
  
  
  };
  new Thread(r).start();
 }
}


```



A. 0123456789 が表示される

B. 02468が表示される


C.13579が表示される

D. コンパイルエラーが発生する


E. 実行時に例外がスローされる




#ポイント

**「ラムダ式内で外側のローカル変数を再代入している」ことが原因でコンパイルエラー**  
`Java のラムダ式では、外側のローカル変数は 「事実上 final（effectively final）」でなければならない`
*ラムダ式内で 再代入してはいけない*

□考察
**なぜ「事実上 final」でないとダメなのか？**  

```
ラムダ式は クロージャとして外側の変数をキャプチャするが、Java は変数をコピーではなく「値」をキャプチャする仕組み。  
そのため、外側の変数が変更可能だと整合性が取れないため、コンパイル段階で禁止されている。  
```
