設問23

次のプログラムのように、リストの要素を条件によって絞り込み、新しいリストを作りたい。
insert code hereに入るコードとして、正しいものを選べ（１つ）



```
import java.util.List;
import java.util.stream.Collectors;


public class Sample {


 public static void main(String[] args){
  List<Integer> list = List.of(1,2,3,4,5,6,7,,8,9,10);
  List<Integer> result = list.stream().filter(n ->n % 2==0)./* insert code here*/;
  result.forEach(System.out::println);
 
 }
}



```


A. toList();

B. collect(Collectors.toList())

C. reduce(Collectors.toList())

D. getList()




#ポイント
B. collect(Collectors.toList())
**filter() の後で 新しい List を作るには、Stream → List への変換（終端操作）が必要**
**Java Stream API で List を作る正しい終端操作は collect(Collectors.toList())**  


C. reduce(Collectors.toList())  
❌**reduce は「1つの値に畳み込む」操作であり、List を作る用途ではない、型も合わないのでコンパイルエラー**  

