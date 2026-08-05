設問4


写真データを扱うプログラムを開発している。より効率よく写真データを読み込むために使用するクラスとして、正しいものを選べ（１つ）


A. java.io.FileReader


B. java.io.InputStream


C. java.io.BufferedReader


D. java.io.BufferedInputStream



#＝バイナリデータ扱うべきは InputStream 系。

□InputStream  
→ バイナリは扱えるが 効率は悪い    
→ 1バイトずつ読み込むため遅い  

□BufferedInputStream  
→ バイナリデータを バッファ付きで高速に読み込める  
→ 写真・動画・音声などに最適  
