設問8


次のコードをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


```
var sql = "select * from item where id = ?";

try(var ps = con.prepareStatement(sql)){
 ResultSet rs = ps.executeQuery();
 // do something

}



```



A. 0件の検索結果が戻される

B. 全件の検索結果が戻される

C. コンパイルエラーが発生する

D. 実行時に例外がスローされる



#ポイント

**PreparedStatement に ? があるのに パラメータを 1 つもセットしていないため、** 
**ps.executeQuery() を呼んだ瞬間に SQLException が必ず発生する**  


`select * from item where id = ?`  
**この ? は 1番目のパラメータ**

本来はこう書くべき：
`ps.setInt(1, someId);`  

しかし問題のコードは：
`ResultSet rs = ps.executeQuery();`   // ← パラメータ未設定のまま実行
**PreparedStatement は「すべての ? に値がセットされていないと実行できない」**  

そのため JDBC ドライバは次のような例外を投げる：
`java.sql.SQLException: Parameter index out of range`  
または  
 
`java.sql.SQLException: No value specified for parameter 1`  

〇結果整理  
**コンパイルは通る（パラメータ設定の有無はコンパイル時にはチェックされない）**  
**実行時に SQLException がスローされる**  