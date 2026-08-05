設問1


デフォルトのロケール情報を持ったLocaleクラスのインスタンスを取得したい。正しいコードを選べ（１つ）


A. Locale locale = System.getDefault();


B. Locale locale = System.locale.getDefault();


C. Locale locale = Locale.getDefault();


D. Locale locale = Locale.getInstance();



#ポイント

`Locale は コンストラクタ or 定数 or getDefault() で取得する`  


↓↓

① コンストラクタで生成する（new Locale）  

```
Locale locale = new Locale("ja", "JP");  
System.out.println(locale);  // ja_JP  
```


② 定数（Locale.JAPAN など）を使う  

```
Locale locale = Locale.JAPAN;  
System.out.println(locale);  // ja_JP  
```


③ Locale.getDefault()（デフォルトロケールを取得）  

```
Locale locale = Locale.getDefault();  
System.out.println(locale);  
```