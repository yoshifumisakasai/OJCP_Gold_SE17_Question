設問15

java.nio.file.Filesクラスの説明として、正しいものを選べ（１つ）


A. ファイルのコピーを行うには、copyメソッドを使う


B. ファイルのコピーを行うには、copyFileメソッドを使う


C. ファイルの移動を行うには、copyメソッドに移動オプションを指定する


D. ファイルの移動を行うには、moveメソッドを使う

E. ファイルの移動を行うには、moveFileメソッドを使う




**ファイルのコピーを行うには、「copyメソッド」を使う**  
`Files.copy(Path, Path, CopyOption...) `  


**ファイルの移動を行うには、「moveメソッド」を使う**  
`Files.move(Path, Path, CopyOption...) が正式な移動メソッド`  

