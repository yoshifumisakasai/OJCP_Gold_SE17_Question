設問14


データベースに登録済みのストアプロシージャsample_procを実行するプログラムを作成している。以下の「insert code here」に入るコードとして、正しいものを選べ（１つ）


□コード  


```
try ( /* insert code here */){

 cs.setString(1, "test");
 cs.setInt(2, 1);
 cs.execute();

}

```


A. var cs = con.prepareCall("sample_proc(?,?)");


B. var cs = con.prepareCall("call sample_proc(?,?)");


C. var cs = con.prepareStatement("sample_proc(?,?)");


D. var cs = con.prepareStatement("call sample_proc(?,?)");