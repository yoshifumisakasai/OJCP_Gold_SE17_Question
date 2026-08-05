設問15


jdepsコマンドのオプションとして、JDKの内部APIでクラスレベルの依存関係を検索するためのもの選べ（１つ）


A. -jdkinternals


B. -verbose:class


C. -apionly


D. -profile





#ポイント

**-jdkinternals**  
**jdeps で JDK の内部 API（sun. や com.sun.）への依存をクラスレベルで調べる**ためのオプション**  



A. -jdkinternals
✔ 正しい  
**JDK の内部 API（非公開 API）への依存を検出するための専用オプション**  

例：
`jdeps -jdkinternals MyApp.jar`

sun.misc.Unsafe  
com.sun.crypto.provider.*    
などの 内部 API 依存を警告してくれる。



B. -verbose:class
✔ クラスレベルの依存を表示するが、JDK 内部 API 専用ではない    
一般的な依存関係の詳細表示。  



C. -apionly
**公開 API のみを対象に依存を表示するもので、内部 API を特定する目的ではない**  




D. -profile
**Java SE のプロファイル（compact1/2/3）を表示するもので、内部 API 依存とは無関係**  

