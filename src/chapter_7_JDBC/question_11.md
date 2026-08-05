設問11

次のコードをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


□コード  

```
var sql = "select * from emp";
try(PreparedStatement ps = con.prepareStatement(sql){

 ResultSet rs = ps.executeQuery();
 System.out.println(rs.getString(2));

}

```

なお、検索する対象となるempテーブルは、以下のレコードが登録されているものとする。

ID    NAME        DEPARTMENT
--------------------------------
1     ALLEN       R&D
2     SCOTT       SALES
3     BILL        ACCOUNTING


A. 「1」と表示される

B. 「2」と表示される

C. 「ALLEN」と表示される

D. 「SCOTT」と表示される

E. コンパイルエラーが発生する

F. 実行時に例外がスローされる