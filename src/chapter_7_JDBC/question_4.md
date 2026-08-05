設問4

JDBCを利用してDBMSと連携するプログラムを作っている。DBMSとの接続を解除するためのメソッドとして、正しいものを選べ（１つ）


A. ResultSetのcloseメソッド


B. ResultSetのfinalizeメソッド


C. Connectionのcloseメソッド


D. Connectionのfinalizeメソッド



#DBMS との接続を解除する


```
Connection con = DriverManager.getConnection(...);
con.close();  // ← DB接続を終了
```
