設問16

java.nio.Filesクラスを使い、java.io.BufferedWriterを追記モードで取得したい。
正しいものを選べ（１つ）


A. Path sample = Paths.get("sample.txt");
   BufferedWriter out = Files.newBufferedWriter(sample);
   
   
B. Path sample = Paths.get("sample.txt");
   BufferedWriter out = Files.newBufferedWriter(sample, StandardOpenOption.APPEND);
   

C. Path sample = Paths.get("sample.txt");
   BufferedWriter out = Files.newBufferedWriter(sample,true);
   
   
D. Path sample = Paths.get("sample.txt");
   BufferedWriter out = Files.newBuffuredWriter(sample,false);
   
 
#📝 各選択肢の正誤ポイント
A  
`Files.newBufferedWriter(sample)`    
**→ オプション未指定なので 上書きモード（CREATE + TRUNCATE_EXISTING）**    
**→ 追記にならない。**  




B（正解）  
`Files.newBufferedWriter(sample, StandardOpenOption.APPEND)`  
**→ APPEND を指定しているので追記モード**  
→ Java SE17 の試験でもこの形が正解。



C  
Files.newBufferedWriter(sample, true)    
→ boolean を受け取るオーバーロードは存在しない。  
→ コンパイルエラー。  

D  
Files.newBuffuredWriter(sample, false)    
→ さらに boolean を受け取るメソッドもない。  
→ コンパイルエラー。  