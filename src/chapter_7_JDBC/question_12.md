設問12

次のコードをコンパイル、実行したときの結果として、正しいものを選べ（１つ）


□コード
  
```
var sql = "select count(*) from item";
try(PreparedStatement ps = con.prepareStatement(sql){

 System.out.println(ps.execute());

}

```
なお、検索する対象となるitemテーブルは、以下のレコードが登録されているものとする。

id    name       
---------------
1     banana       
2     apple     
3     orange    


A. 「false」と表示される


B. 「true」と表示される


C. 「2」と表示される


D. 「3」と表示される


E. コンパイルエラーが発生する


F. 実行時に例外がスローされる
