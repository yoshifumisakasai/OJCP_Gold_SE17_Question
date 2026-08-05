設問25

マルチスレッド・アプリケーションで、あるコレクションを複数のスレッドで共有している。一方のスレッドがコレクションから要素を読みだしている最中に、もう一方が変更を加えても例外が発生しないコレクションはどれか。正しいものを選べ（１つ）


A. ArrayList


B. Vector


C. ThreadSafeList


D. CopyOnWriteArrayList


#CopyOnWriteArrayList だけ例外が発生しないのか

マルチスレッド環境で 片方が読み取り中に、もう片方が書き込みを行うとき、  
普通のコレクションは ConcurrentModificationException を投げる可能性がある。  

しかし CopyOnWriteArrayList は唯一これを投げない。  

理由：
**書き込み時に内部配列を丸ごとコピーして新しい配列を作るため、読み取り中のスレッドは安全に古い配列を読み続けられる。**  

`「読み取りと書き込みが完全に分離されている」`  



□→ 非スレッドセーフ  
読み取り中に書き込みがあると ConcurrentModificationException が発生する。