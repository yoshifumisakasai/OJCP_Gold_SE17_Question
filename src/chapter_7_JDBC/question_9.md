設問9


JDBCを使ったデータベースプログラミングをしている。UPDATE文を実行したときの結果、何件更新されたかを調べたい。PreparedStatementのメソッドとして、最も適切なものを選びなさい（１つ）


A. executeUpdateメソッド

B. executeQueryメソッド

C. executeメソッド

D. executeBatchメソッド




✔ A. executeUpdate
**INSERT / UPDATE / DELETE 用**
**戻り値は更新件数（int）**

例：
`int count = ps.executeUpdate();`  
`System.out.println(count + "件更新されました");`  




❌ B. executeQuery  
**SELECT 用**  
戻り値は ResultSet  
**更新件数は返さない**  



❌ C. execute
**戻り値は boolean（結果が ResultSet かどうか）**  
*更新件数を得るには getUpdateCount() が必要*  
使えなくはないが 最も適切ではない  



❌ D. executeBatch
**バッチ処理用**  
**複数 SQL の更新件数を配列で返す**  

単発の UPDATE には不適切  
