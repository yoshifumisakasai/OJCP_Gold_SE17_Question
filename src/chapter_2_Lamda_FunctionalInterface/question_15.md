設問15

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.function.Predicate;


public class Q7 {
 public static void main(String[] args){
  Predicate<Integer> p1 = x -> x >0;
  Predicate<Integer> p2 = x -> x <100;
  System.out.println(p1.or(p2).test(100));
 }
}


```

A. 「true」と表示される

B. 「false」と表示される

C. コンパイルエラーが発生する

D. 実行時に例外がスローされる




#ポイント

**or の短絡評価**
**true OR false は true**  
`OR は短絡評価なので、左が true の時点で右は評価されても結果は変わらない`  


`p1.or(p2).test(100)`  
**(100 > 0) OR (100 < 100)  **
を評価する。

