設問14


java.nio.file.Pathとjava.nio.file.Filesを使って、新しくファイルを作成しようとしている。
次のコードの説明として正しいものを選べ（１つ）


```
Path dir = Paths.get("a", "b");
Path file = dir.resolve(Paths.get("data.txt"));
Files.createFile(file);



```

A. カレントディレクトリ内にdata.txtができる


B. a/bディレクトリ内にdata.txtができる


C. aディレクトリ内にdata.txtができる


D. bディレクトリ内にdata.txtができる


E. b/aディレクトリ内にdata.txtができる



#ポイント

`Path file = dir.resolve(Paths.get("data.txt"));`  
**resolve の動作：**  

右側が相対パス → 左側に結合  

右側が絶対パス → 右側をそのまま返す  
