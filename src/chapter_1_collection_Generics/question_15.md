設問15

Mapオブジェクトに格納されているキーと値を取り出して表示する場合、「insert code here」に入るコードとして正しいものを選べ（１つ）

```
import java.util.Map;


public class Test{
 public static void main(String[] args){
  var a = Map.entry(1,"A");
  var b = Map.entry(2,"B");
  var c = Map.entry(3,"C");
  
  Map<Integer, String> map = Map.ofEntries(a,b,c);
  
  for(//insert code here){
   System.out.println(entry.getKey()+":"+entry.getValue());
  }
 
 }

}


```

A. Map<Integer, String> entry:map.getEntry();


B. Set<Integer, String> entry:map.entrySet();


C. Map.Entry<Integer, String> entry: map.entrySet();


D. Set.Entry<Integer, String> entry: map.getEntry();




#ポイント

`Map.Entry<Integer, String> entry : map.entrySet()`  

**entrySet() は Set<Map.Entry<K,V>> を返す**  
**Set は 1 つの型パラメータしか取らない**  



〇まとめ（Java Gold 的に重要）  
Map の for-each でキーと値を取り出すときは必ず：


```
for (Map.Entry<K,V> entry : map.entrySet()) {
    ...
}
```
この形だけが正しい。



🎯 正解：C
コード
Map.Entry<Integer, String> entry : map.entrySet()
✔ entrySet() は Set<Map.Entry<K,V>> を返す
map.entrySet() の型は：

コード
Set<Map.Entry<Integer, String>>
だから for-each のループ変数は Map.Entry<Integer, String> でなければならない。






❌ A がダメな理由
コード
Map<Integer, String> entry : map.getEntry();
*getEntry() メソッドは存在しない*  

ループ変数の型も Map になっていて不正







❌ B がダメな理由
コード
Set<Integer, String> entry : map.entrySet();
Set<Integer, String> という型は存在しない

Set は 1 つの型パラメータしか取らない

正しくは Set<Map.Entry<Integer,String>>








❌ D がダメな理由

Set.Entry<Integer, String> entry : map.getEntry();
Set.Entry という型は存在しない

*getEntry() も存在しない*  
