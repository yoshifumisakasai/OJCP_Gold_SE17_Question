設問17


java.nio.file.Filesクラスのメソッドで、引数で渡したディレクトリの中にさらにサブディレクトリがあったとき、その中まですべて再帰的に探索するメソッドとして、正しいものを選べ（１つ）

A. listメソッド


B. walkメソッド


C. findメソッド


D. listFilesメソッド


#ポイント
**java.nio.file.Files のメソッドで 再帰的にディレクトリを探索するのは walk**  


`Files.walk(Path start)`  
*サブディレクトリを含めて 深さ優先で再帰的に探索する*  
*戻り値は Stream<Path>*  

※ディレクトリもファイルもすべて列挙される  

