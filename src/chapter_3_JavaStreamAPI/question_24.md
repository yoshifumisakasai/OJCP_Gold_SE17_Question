設問24

次のプログラムのinsert code hereに入るコードとして、最も適切なものを選びなさい（１つ）



□コード1

```
public class Department{

 private String name;
 public Department(String name){
  this.name = name;
 
 }
 
 public String getName(){
 
  return name;
 }
 
 @Override
 public int hashCode(){
 
  return name.hashCode();
 }

 @Override
 public boolean equals(Object obj){
 
  if(obj instanceof Department){
   Department other = (Department) obj;
   return this.name.equals(other.name);
  
  }
  return false;
 
 }
}
```




□コード2

```
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Sample{

 public static void main(String[] args){
  Department tokyo = new Department("Tokyo");
  Department osaka = new Department("Osaka");
  
  List<Employee> list = List.of(new Employee("Johnny",tokyo),new Employee("Bond",osaka),new Employee("Michey",tokyo),new Employee("Sara",osaka);
 
 /*insert code here*/ result = list.stream().collect(Collectors.groupingBy(Employee::getDept));
 //do somehing
 }

}


```

A. Map<Department, Employee>


B. Map<List<Department>, List<Department>>


C. Map<Department, List<Employee>>


D. List<Employee>


E. List<Department>



#理解ポイント
ollectors.groupingBy(Employee::getDept) の戻り値は キーが Department、値がその部署に属する Employee のリスト  


#groupingBy の型
**Map<K, List<T>>**  
K = Employee::getDept の戻り値 → Department  
T = Stream の要素 → Employee  

**groupingBy は「キー：グループ化の基準」「値：そのグループに属する要素のリスト」になる**  
