設問8

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.ArrayList
import java.util.List;


public class Exercise{
 public static void main(String[] args){
  List<? extends Number> list = new ArrayList<Integer>();
  list.add(10);
  list.add(20);
  list.add(30);
  
  for(Number n :list){
   System.out.println(n);
  }
 
 
 
 }



}


```


A. addメソッドの行でコンパイルエラーが発生する

B. for文でコンパイルエラーが発生する

C. 「10」、「20」「30」と表示される

D. 実行時に例外がスローされる



#ポイント


**「? extends Number」** は「Numberのサブクラスのどれか」を意味します  

Integer  
Double  
Long 
Float  

`どの型なのかコンパイラには分かりません`  


`List<? extends Number> list = new ArrayList<Integer>();`  
`list.add(10);`   // Integer  

**コンパイラはList<Double>である可能性も考えます**  

*list.add(10);* // IntegerをDoubleのリストに追加？  

という危険な操作になるため、コンパイルエラー  

