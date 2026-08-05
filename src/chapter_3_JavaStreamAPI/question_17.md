設問17

次のプログラムの、「insert code here」に入るコードとして、正しいものを選べ（１つ）


```
import java.util.Arrays;
import java.util.List;


public class Test{

 public static void main(String[] args){
 
  List<Integer> list = Arrays.asList(5,4,3,2,1);
  list.stream()
  ./* insert code here */ ((a,b) -> {
  
  if(a < b) return -1;
  if(b < a) return 1;
  return 0;
  
  })
  .forEach(System.out::println);
 }

}


```


A. sort


B. sorting


C. sorted


D. compare


#ポイント
**Stream に対して Comparator を渡して並び替えるメソッドは sorted(Comparator) **  

✔ sorted(Comparator<? super T>)  
Stream の中間操作  

Comparator を受け取って並び替える  
**今回の (a,b)->{...} はまさに Comparator**  
