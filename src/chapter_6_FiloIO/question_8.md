設問8

java.io.ConsoleクラスのreadPasswordメソッドの戻り値の型として、正しいものを選べ（１つ）


A. char[]


B. String


C. CharSequence



D. InputStream


#Console.readPassword() の戻り値は char[]   

`char[] password = console.readPassword();`  

✔ セキュリティのために String ではなく char[] を使う  

**〇String は不変（immutable）**    
→ メモリ上に残り続ける  
→ ガベージコレクションされるまで消せない  
→ パスワードがメモリ dump に残る危険がある  

**〇char[] は可変**    
→ 読み終わったら Arrays.fill(password, ' ') で即座に消せる  
→ メモリ上にパスワードを残さない  

Java のセキュリティガイドラインでも パスワードは char[] で扱うべきとされている。