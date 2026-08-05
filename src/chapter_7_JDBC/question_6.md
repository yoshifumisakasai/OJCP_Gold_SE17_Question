設問6


PreparedStatementオブジェクトを取得する方法として、正しいものを選べ（１つ）
なお、変数conは、Connectionオブジェクトとする。


A. PreparedStatement ps = con.prepareStatement();


B. PreparedStatement ps = con.prepareStatement("select * from emp");


C .var ps = con.getPreparedStatement("select * from emp");


D. var ps = con.createPreparedStatment("select * from emp");


#PreparedStatement
正しい方法は Connection の prepareStatement(String sql) を呼ぶこと  
※❌引数なしの prepareStatement() は存在しない  
※SQL 文を必ず渡す必要がある  

`PreparedStatement ps = con.prepareStatement("select * from emp");`  

