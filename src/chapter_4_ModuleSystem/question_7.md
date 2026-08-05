設問7


module-info.javaでexportsされていないパッケージを、一時的に利用してコンパイルしたい。
javacコマンドのオプションとして正しいものを選べ（１つ）


A. --add-exports


B. --exports


C. -add


D. --add-modules



#ポイント
コンパイル時に、exports されていないパッケージを一時的に利用したい場合、　　
使うべき javac オプションは --add-exports。　　

■重要ポイント  
**--add-exports は javac では効かない（実行時専用）ため、実際にはコンパイルは通らない**  
