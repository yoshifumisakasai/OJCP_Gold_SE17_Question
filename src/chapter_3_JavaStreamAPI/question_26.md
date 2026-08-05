設問26

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class Sample{
 public static void main(String[] args){
  List<String> list = Arrays.asList("banana", "apple", "orange");
  Stream<String> stream = list.stream();
  Set keys = stream.collect(Collectors.partioningBy(str -> str.length() > 5)).keySet();
  keys.forEach(System.out::println);
 
 }


}



```


A. 「true」「false」と表示される

B. 「TRUE」「FALSE」と表示される

C. 「banana」「orange」と表示される

D. コンパイルエラーが発生する

E. 実行時に例外がスローされる


#ポイント

**Collectors.partitioningBy(...) は boolean をキーにした Map<Boolean, List<T>> を返す**   

`その keySet() を取り出すので、出力されるのは キー（true / false）だけ`  


□仕様  
`public static <T> Collector<T,?,Map<Boolean,List<T>>> partitioningBy(Predicate<? super T> predicate)`  

`public static <T,D,A> Collector<T,?,Map<Boolean,D>> partitioningBy(Predicate<? super T> predicate, Collector<? super T,A,D> downstream)`  
