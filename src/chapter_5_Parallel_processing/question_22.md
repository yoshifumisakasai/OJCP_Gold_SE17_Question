設問22

java.util.concurrent.Callableインタフェースを使ってタスクを定義している。タスク内で例外SampleExceptionをスローした場合、それを受け取る側では何型の例外を補足するcatchブロックを用意すればよいか。最も適切なものを選びなさい（１つ）


A. SampleException


B. ExecutionException


C. FutureException



D. ConcurrentException


#ExecutionException
Callable が例外を投げた場合、  
それを受け取る側（＝Future#get() を呼ぶ側）では 直接その例外は飛んでこない。  

代わりに、Java は例外を ExecutionException にラップして投げる。  

□コード例  

```
Callable<Integer> task = () -> {
    throw new SampleException("エラー発生");
};
Future<Integer> future = executor.submit(task);

future.get(); 

```

future.get() は SampleException ではなく ExecutionException を投げる。  

内部的処理のイメージ：  

`ExecutionException: java.lang.SampleException`  
つまり、catch すべきは ExecutionException  
**Future#get() は SampleException をラップして返す**
**Callable 内の例外は必ず ExecutionException に包まれて届く。**
