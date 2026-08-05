設問7

次のプログラムの「insert code here」に入るコードとして、正しいものを選べ（１つ）



コード

```
import java.util.function.*;

public class Main{

 public static void main(String[] args){
 
  /* insert code here */ func = (str) -> {
  
   return Integer.parseInt(str);
  };
  
  System.out.println(func.apply("100") * 2);
  }
  
 }


}



```


A. Consumer


B. Function


C. Supplier


D. Predicate



#観点
ラムダ式 `(str) -> Integer.parseInt(str) `  

引数あり（String）  
戻り値あり（Integer）  
apply を使っている  

**Function<T,R> に一致する**  
