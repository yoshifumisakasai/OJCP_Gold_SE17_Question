設問28


次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;


public class Sample {
 public static void main(String[] args) {
  List<Integer> list = Arrays.asList(1,2,3);
  Stream<Integer> stream = list.stream();
  System.out.println(stream.count());
  stream.forEach(System.out::println);
 
 }


}

```

A. 「3」「1」「2」「3」と表示される

B. 「2」「1」「2」「3」と表示される

C.　コンパイルエラーが発生する

D. 実行時に例外がスローされる


#ポイント
`stream.count() を呼んだ時点で stream は消費されて閉じられる（終端操作）`  
*その後に stream.forEach(...) を呼ぶと、「既に操作済みのストリームを再利用した」ため例外が発生する*  

〇終端操作は以下の性質を持つ：　　

```
ストリームの要素をすべて消費する
ストリームを closed 状態にする
以降、そのストリームは 再利用不可
Java Stream は「一度きりの消費モデル」
```



※終端操作後に再度操作するとどうなるかについて  
**再度ストリームを走査しようとするため、Java は以下の例外を投げる：**  
`java.lang.IllegalStateException: stream has already been operated upon or closed`  

