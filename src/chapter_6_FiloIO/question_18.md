設問18


java.nio.file.FilesクラスのwalkFileTreeメソッドで利用するjava.nio.file.FileVisitorインタフェースがサポートするイベントとして、誤っているものを選べ（１つ）



A. ディレクトリに入るとき


B. ディレクトリから出るとき


C. ファイルに遭遇したとき

D. ファイルの処理に失敗したとき


E. ファイルの処理が終了したとき



#ポイント
🎯 FileVisitor がサポートする 4 つのイベント  
`FileVisitor<T> インタフェースには 4つの抽象メソッドしかありません。`  
 

・ディレクトリに入るとき	preVisitDirectory  
・ディレクトリから出るとき	postVisitDirectory  
・ファイルに遭遇したとき	visitFile	 
・ファイルの処理に失敗したとき	visitFileFailed	 


**public interface FileVisitor<T>**
ファイルのビジターです  
**このインタフェースの実装は、ファイル・ツリー内の各ファイルをビジットするFiles.walkFileTreeメソッドに渡されます**  