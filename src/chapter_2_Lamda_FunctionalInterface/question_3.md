設問3

次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）

□コード1

```
public class Main{

 public static void main(String[] args){
 
  String val = "A";
  Function f = (val) -> {
  
   System.out.println(val);
  
  }
  
  f.test("B");
 
 }


}
```

□コード2

```
interface Function {

 void test(String val);
}

```



A. Aが表示される

B. Bが表示される

C. コンパイルエラーが発生する

D. 実行時に例外がスローされる



#ポイント

```
String val = "A";
Function f = (val) -> {
    System.out.println(val);
};
```
**外側にも val があり、ラムダ式の引数名も val になっている**  

**Java のラムダ式では 外側の変数名と同じ名前をパラメータに使うことは禁止**  

