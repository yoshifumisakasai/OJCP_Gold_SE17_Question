設問9


次の図のようなモジュールグラフがあったとき、module1でmodule3に属するパッケージのクラスを利用する際の説明として、正しいものを選べ（１つ）


■モジュールフラフ  

```
module1  

↓  

module2  
 

↓  

module3  
```


A. module1のmodule-info.javaで、module2をrequiresで宣言する


B. module1のmodule-info.javaで、module2をrequires transitiveで宣言する


C. module2のmodule-info.javaで、module3をrequiresで宣言する


D. module2のmodule-info.javaで、module3をtransitive 宣言する


#モジュールグラフの見方

module1 は module2 に依存  
 
module2 は module3 に依存  


module2 が module3 の依存を “公開” するため、module1 は module3 を 自分で requires しなくても使える。  

**推移的依存（transitive dependency）**  
