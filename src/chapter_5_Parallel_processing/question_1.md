設問1


次のプログラムをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
public class Main{
 public static void main(String[] args){
  Thread t = new Thread() {
  
   @Override
   public synchronized void start(){
    super.start();
    System.out.println("A");
   
   }
   
   @Override
   public void run(){
    super.run();
    System.out.println("B");
   
   }
  
  
  
  };
 t.run();
 
 }


}



```



A. 「A」だけが表示される

B. 「B」だけが表示される

C. 常に「A」「B」の順に表示される


D. 常に「B」「A」の順に表示される


E. 「A」と「B」の両方が表示されるが、順序は不定である




#ポイント

**t.run() を呼んでいるため スレッドは開始されず、単なるメソッド呼び出しになる**  
*start() は一切呼ばれず、run() の中の "B" だけが表示される*  

