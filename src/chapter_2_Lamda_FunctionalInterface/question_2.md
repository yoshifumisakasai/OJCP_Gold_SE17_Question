設問2

次のプログラムの「insert code here」に入るコードとして、誤っているものを選べ（２つ）


```
public class Main{

 public static void main(String[] args){
 
  // insert code here
  
  System.out.println(f.test("Lambda"));
 
 }
 
 private static interface Function {
  String test(String name);
 
 }

}

```



A. Function f = (name) -> { return "hello, " + name; };

B. Function f = (name) -> { "hello, " + name; };

C. Function f = (name) -> return "hello, " + name;

D. Function f = (name) -> "hello, " + name;

E. Function f = name -> { return "hello, " + name; };



#理由（ラムダ式の構文ルールに基づく厳密な解説）
ブロック { ... } を使う場合は return が必須

