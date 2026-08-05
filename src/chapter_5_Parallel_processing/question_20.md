設問20


次のコードを実行したとき、java.util.concurrent.Futureインタフェースのgetメソッドの戻り値として、正しいものを選べ（１つ）


```
Future<Integer> future = exec.submit(() -> {

 try{
 
 }catch(InterruptedException e ){
 
  throw new RuntimeException(e);
 }

}, 0);

```


A. 負の整数


B. 0


C. null



D. RuntimeExceptionがスローされる


#上記コード： submit の形は Runnable + result値 を渡すオーバーロード  


`Future<Integer> future = exec.submit(Runnable task, Integer result);`  
Runnable は 戻り値を返さないが、  
submit に渡した 第2引数（result） がそのまま Future.get() の戻り値になる。  

※今回のコードでは result = 0 を渡しているため、Future.get() は 0 を返す。  



#Runnable の submit は 2 種類ある：

① submit(Runnable task)  
→ **Future<?> が返り、get() は null**  



② submit(Runnable task, T result)  
→ **Future<T> が返り、get() は result の値**  


※今回のコードは ② のパターン。  
