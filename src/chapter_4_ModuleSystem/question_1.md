設問1


次の説明として正しいものを選べ（2つ）

A. モジュールの設定は、module-info.javaに記述する


B. モジュールの設定では、どのパッケージを公開するかを記述する


C. モジュールの設定では、どのパッケージを利用するかを記述する


D. module-info.javaがなくてもモジュール化することができる





**JPMS（Java Platform Module System）の設定ファイルは module-info.java **

□外部に公開するパッケージを指定する  
`exports パッケージ名;`  

※(module-info.java がない場合は 無名モジュール または 自動モジュール になるが、これは「モジュール化された」とは言えない)  
※Java Gold の文脈では module-info.java がない＝モジュール化されていない と判断される  


□利用するのは パッケージではなくモジュール  
`requires モジュール名;`  
