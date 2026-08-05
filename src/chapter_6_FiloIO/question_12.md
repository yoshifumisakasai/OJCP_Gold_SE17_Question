設問12


java.nio.file.Pathを使ったコードとして、コンパイルエラーになるものを選べ。
なお、Pathsはjava.nio.file.Pathsクラス、Fileはjava.io.Fileクラス、Filesは、java.nio.file.Filesクラスとする（１つ選択）


A. Path path = Paths.get("dir/sample.txt");


B. Path path = Paths.get("dir", "sample.txt");


C. Path path = new File("sample.txt").toPath();


D. Path path = Files.get("sample.txt");




#ポイント

📘 各選択肢を丁寧に確認  
A. `Path path = Paths.get("dir/sample.txt");`  
→ 正しい  

Paths.get(String) は有効。  
"dir/sample.txt" を表す Path が生成される。  



B. `Path path = Paths.get("dir", "sample.txt");`  
→ 正しい

Paths.get(String first, String... more)    
複数のパス要素を結合できる。 




C. `Path path = new File("sample.txt").toPath();`  
→ 正しい  

File#toPath() は有効。  
File → Path の変換は普通に使う。  




D. `Path path = Files.get("sample.txt");`    
→ コンパイルエラー  

**Files クラスには get() メソッドが存在しない**  

Files にあるのは：

Files.readAllLines(...)

Files.copy(...)

Files.move(...)

Files.exists(...)

Files.newBufferedReader(...)

etc.

**Path を取得するメソッドは Paths.get() であり、Files.get() は存在しない**  

