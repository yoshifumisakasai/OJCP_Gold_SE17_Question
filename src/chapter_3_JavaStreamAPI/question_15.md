設問15

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


□コード1

```
public class Value{

 private String data;
 public Value(String data){
 
  this.data = data;
 }
 
 @Override
 public int hashCode(){
 
  return 100;
 }
 
 @Override
 public boolean equals(Object obj){
 
  return true;
 }

}
```



□コード2

```
import java.util.Arrays;
import java.util.List;

public class Test {

 public static void main(String[] args){
 
 List<Value> list = Arrays.asList(new Value("A"),new Value("B"),new Value("C"),new Value("A")); 
 
 long size = list.stream().distinct().count();
 System.out.println(size);
 }

}

```


A. 「1」と表示される


B. 「3」と表示される


C. 「4」と表示される


D. コンパイルエラーが発生する


E. 実行時に例外がスローされる

