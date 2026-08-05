設問5


JDBCで提供されているインタフェースのうち、パラメータを受け取らないSQLを実行するためのものを選べ（１つ）


A. java.sql.Statement


B. java.sql.PreaperedStatement


C. java.sql.CallableStatement


D. java.sql.NonParameterizedStatement



#ポイント

パラメータを受け取らない SQL（＝通常の静的 SQL）を実行するインタフェースはStatement  

PreparedStatement や CallableStatement は パラメータを扱うためのインタフェース  


■パラメータなしの SQL を実行するための基本インタフェース(Statement)    

```
Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM users");
```
