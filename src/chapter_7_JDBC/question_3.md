設問3


JDBCを使用してデータベースと接続するクラス、およびメソッドとして正しいものを選べ（１つ）


A. ConnectionクラスのgetConnectionメソッド


B. ConnectionManagerクラスのgetConnectionメソッド


C. DriverクラスのgetConnectionメソッド


D. DriverManagerクラスのgetConnectionメソッド



#JDBC でデータベースに接続する
`DriverManager.getConnection()`  
これは JDBC の最も基本的な API  

・Connection インターフェース は「接続済みのオブジェクト」であり、接続を作るクラスではない  
・インタフェースDriver は JDBC ドライバが実装するインタフェースだが、アプリ側が直接使うことはない  