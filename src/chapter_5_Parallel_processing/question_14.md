設問14


あらかじめ、いくつかのスレッドを作ってプールしておき、時間の経過で不要なスレッドを削除するExecutorServiceを取得するExecutorsクラスのメソッドとして、正しいものを選べ（１つ）


A. newSingleThreadExecutorメソッド


B. newFixedThreadPoolメソッド


C. newCachedThreadPoolメソッド


D. newManagedThreadPoolメソッド




#newCachedThreadPool  
1) あらかじめいくつかのスレッドを作ってプールしておく  
→ **キャッシュされたスレッドを再利用する仕組み**  


2) 時間の経過で不要なスレッドを削除する
→ **アイドル状態のスレッドを 60 秒後に破棄する仕組み**  

