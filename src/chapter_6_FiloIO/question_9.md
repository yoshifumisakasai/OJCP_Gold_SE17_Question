設問9

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Scanner;

public class Exe{

 public static void main (String[] args){
  
  Scanner scan = new Scanner("A,B,C,D,E");
  scan.useDelimiter(",");
  
  try(scan){
  
   scan.next();
   scan.next();
   scan.next();
   scan.next();
   System.out.println(scan.next());
  
  
  }
 
 
 
 }


}

```

A. 「E」と表示される

B. 「null」と表示される

C. コンパイルエラーが発生する

D. 実行時に例外がスローされる



#ポイント

**クラスScanner**  

すべての実装されたインタフェース:Closeable, AutoCloseable, Iterator<String>  

`public final class Scanner extends Object implements Iterator<String>, Closeable`  
**正規表現を使用してプリミティブ型および文字列の構文解析が可能な、単純なテキスト・スキャナ**  


