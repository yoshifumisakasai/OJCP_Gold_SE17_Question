設問18

次のプログラムの、「insert code here」に入るコードとして、正しいものを選べ（１つ）


```
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;


public class Test {

 public static void main(String[] args){
 
  List<Integer> list = Arrays.asList(1,2,3,4,5);
  /*insert code here*/ = list.stream().map(n -> String.valueOf(n));
 }

}

```

A. Stream<String> result


B. Stream<Integer> result


C. List<String> result


D. List<Integer> result



#ポイント

**list.stream() の戻り値型は Stream<Integer> になる点**  

**map は「型を変える」中間操作で、Integer → String に変換している**  
