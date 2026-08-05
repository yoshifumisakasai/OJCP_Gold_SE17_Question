設問3


libディレクトリにあるsampleモジュールを実行したい。
エントリーポイントを持つクラスをcom.test.Helloとしたときのコマンドとして正しいものを選べ（１つ）


A. java -m lib sample/com.test.Hello


B. java --module-path lib com.test.Hello


C. java --module-path lib -m com.test.Hello


D. java --module-path lib -m sample/com.test.Hello


E. java --module-path lib -m sample.com.test.Hello


■モジュールを実行する正しい書式は：  
`java --module-path <モジュールの場所> -m <モジュール名>/<メインクラス>`  
