設問7


次のコードをコンパイル、実行したときの結果として、正しいものを選べ（１つ）



```
var sql = "delete from item where id = ?";

try(var ps = con.prepareStatement(sql)){
 ps.setInt(0,1);
 ps.executeUpdate();
}



```


A. プログラムは正常に動作し、データベースから１件のデータが削除される


B. プログラムは正常に動作し、データベースからデータが削除されることはない


C. コンパイルエラーが発生する


D. 実行時に例外がスローされる




#ポイント

ps.setInt(0, 1);  
この 「0」 が致命的    

**PreparedStatement のパラメータ番号は 1 から始まるため、0 を指定すると 実行時に SQLException が必ず発生する**  
`java.sql.SQLException: Invalid parameter index 0.`  
