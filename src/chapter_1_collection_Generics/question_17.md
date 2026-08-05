設問17


次のプログラムを確認してください




```
public class Product{
 private int id;
 public Product(int id){
  super();
  this.id = id;
 }

 public int getId(){
  return id;
 
 }

}

```


このProductクラスのidフィールドで比較を行うComparatorインタフェースのメソッド実装として、正しいものを選べ（１つ）

A. Comparator<Product> c = p -> p.getId();


B. Comprator<Procuct> c = (p1, p2) -> p1.getId() - p2.getId();


C. Comparator<Product> c = p -> p.hashCode();


D. Comparator<Product> c = (p1, p2) -> p1.getId() > p2.getId();




#ポイント

Comparatorインタフェースの抽象メソッド：  

`int compare(T o1, T o2)`  
つまり 引数 2 つ・戻り値 int が必須


`Comparator<Product> c = (p1, p2) -> p1.getId() - p2.getId();`  

**引数のラムダ式（p1, p2）**  
**Comparator の抽象メソッドは compare(T o1, T o2) なので、ラムダ式は 2 つの引数を取らなければならない。** 

`戻り値は int`  

**負 → p1 が前**  

**0 → 同値**  

**正 → p2 が前**  

