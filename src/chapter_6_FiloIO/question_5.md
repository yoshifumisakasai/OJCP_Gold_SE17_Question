設問5


次のコードの説明として、正しいものを選べ（１つ）

`FileWriter out = new FileWriter("output.txt", false);`


A. 常に新しいファイルを作成する


B. 対象のファイルが存在しなければ書き込まない


C. 追記モードで書き込む


D. 上書きモードで書き込む



#FileWriter の第2引数の意味
FileWriter(String fileName, boolean append) の第2引数は 追記モードかどうか を指定する。  

・true → 追記モード（append）  

・false → 上書きモード（overwrite）  