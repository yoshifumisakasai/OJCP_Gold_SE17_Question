設問1

次のプログラムの「insert code here」に入るコードとして、正しいものを選べ（１つ）


□コード1

```
interface Algorithm{

 void perform(String name);

}

```


□コード2

```
class Service {

 private Algorithm logic;
 public void setLogic(Algorithm logic){
 
  this.logic = logic;
 
 }
 
 public void doProcess(String name){
 
  System.out.println("start");
  this.logic.perform(name);
  System.out.println("end");
 
 }

}

```


□コード3

```
public class Main{

 public static void main(String[] args){
 
  Algorithm algorithm = /* insert code here */ -> {
  
   System.out.println("hello, " + name);
  
  };
  
  Service s = new Service();
  s.setLogic(algorithm);
  s.doProcess("Lambda");
 
 }

}

```


A. ()

B. (name)

C. (String)

D. (String name)
