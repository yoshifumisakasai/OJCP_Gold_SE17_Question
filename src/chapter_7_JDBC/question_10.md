設問10
{
次のコードをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


□コード  

```
var sql = "delete from item where id = ?";
try(var ps = con.prepareStatement(sql){

 ps.setInt(1,1);
 ps.executeUpdate("update item set name = 'test' where id = ?");

}

```


A. DELETE文が実行される


B. UPDATE文が実行される


C. コンパイルエラーが発生する


D. 実行時に例外がスローされる
