設問2


次のコードの、insert code hereに宣言できるデータ型として、正しいものを選べ（１つ）



□コード1  

```
public class Value<T> {
 T val;
 public Value(T val){
  super();
  this. val = val;
 
 }
 
 public T getVal(){
  return val;
 }

}

```

□コード2  

```

public static void main (Striong[] args){
 Value v = new Value("Hello");
 /* insert code here */   a = v.getVal();
 }
}
```

A. Object

B. String

C. Value

D. T


#ポイント

`Value v = new Value("Hello");`  
**ここで Value を 型引数なし（raw type） で使っている**  
**Java の仕様では、raw type を使うと、T は自動的に Object とみなされる**  


*Value v の v.getVal() の戻り値型は Object*  
*v.val の型も Object*  