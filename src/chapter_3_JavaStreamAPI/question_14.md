設問14

次のプログラムを実行して、【実行結果】に示した結果を得たい。
「insert code here」に入るコードとして、正しいものを選べ（１つ）


□コード

```
import java.util.Arrays;
import java.util.List;


public class Sample{

 public static void main(String[] args){
 
  List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
  list.stream(). /* insert code here */
  .forEach(System.out::print);
 
 }

}

```

□実行結果
`678910`  



A. filter(n -> n < 5)


B. filter(n -> n > 5)


C. map(n -> n > 5)


D. map(n -> n < 5)