設問13

java.nio.file.Filesクラスを使ってファイルを作成するとき、誤って既存のファイルと同じパスを指定してしまった。結果として正しいものを選べ（１つ）


A. プログラムは正しく終了し、既存のファイルは空のファイルで上書きされる


B. プログラムは正しく終了し、既存のファイルにはそのまま何も起こらない


C. 実行時に例外がスローされる


D. 結果を表すOptionalクラスが戻される








#🎯 なぜ C が正しいのか（要点）
java.nio.file.Files を使ってファイルを作成する代表的なメソッドは：  

Files.createFile(Path path)  

Files.createDirectories(Path path)  

Files.createDirectory(Path path)   
など  




※*createFile は、指定したパスに既にファイルが存在している場合：*  

`java.nio.file.FileAlreadyExistsException`  
**上記例外をスローすることで、既存ファイルを上書きしない**  
