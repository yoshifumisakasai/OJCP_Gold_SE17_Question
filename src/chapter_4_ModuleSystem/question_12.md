設問12

モジュールを利用したコマンドとして、正しいものを選べ（１つ）
なお、AppモジュールがLibモジュールを利用し、モジュール定義ファイルは正しく定義されているものとする。


A. javac --module modules src/Main.java src/module-info.java


B. javac --module modules/lib.jar src/Main.java src/module-info.java



C. java --module modules App/Main


D. java --module-path modules --module App/Main

**App モジュールを module-path から探す**  
**App モジュール内の Main クラスを実行**  




#ポイント  
java コマンドでモジュールを実行する場合は --module-path と --module を使う


□--moduleオプション  

``` 
--module の書式は  
<モジュール名>/<メインクラスの完全修飾名>  
```


□--module-pathオプション  

```--module-path は「モジュール（名前付きモジュール・自動モジュール）を探しに行く場所を指定するオプション」。
```


**--module は javac には存在しない**  

