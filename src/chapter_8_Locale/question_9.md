設問9


通貨を表す数値のフォーマットを実行したい。
この場合に使用するNumberFormatクラスのメソッドとして正しいものを選べ（１つ）


A. getInstanceメソッド

B. getIntegerInstanceメソッド

C. getCurrencyInstanceメソッド


D. getCurrencyメソッド

#ポイント
**通貨フォーマットを行う場合に使う NumberFormat のメソッドは getCurrencyInstance()**  


〇試験で覚えるべき NumberFormat 系メソッド  

```
getInstance()	一般的な数値  
getIntegerInstance()	整数  
getCurrencyInstance()	通貨  
getPercentInstance()	パーセント  
```


```
NumberFormat nf = NumberFormat.getCurrencyInstance();  
System.out.println(nf.format(1000.5));  
```
// → ￥1,000.50（Locale が JAPAN の場合）  

