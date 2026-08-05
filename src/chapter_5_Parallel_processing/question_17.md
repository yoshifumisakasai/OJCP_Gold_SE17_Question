設問17


マルチスレッドで、タスクをほぼ一定間隔で実行したい。java.util.concurrent.ScheduledExectorServiceインタフェースのどのメソッドを使用すればよいか。正しいものを選べ（１つ）


A. scheduleメソッド


B. scheduleAtFixedRateメソッド


C. scheduleWithFixedDelayメソッド


D. scheduleDelayメソッド


#開始時刻を基準に一定間隔で実行  

例）→ 初回 1秒後、以降は 毎回 3秒周期で実行  
`scheduler.scheduleAtFixedRate(task, 1, 3, TimeUnit.SECONDS);`  