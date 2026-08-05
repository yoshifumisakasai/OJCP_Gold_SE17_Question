設問13


java.util.ServiceLoaderに関する説明として、誤っているものを選びなさい（１つ）


A. SPIを実現するためのクラスである


B. META-INF/services内のファイルを検索する


C. クラスファイルをロードするためのクラスである


D. loadメソッドにはclassリテラルを渡す




#ポイント

**java.util.ServiceLoader は サービス実装（SPI）を発見してロードする仕組みであり、一般的なクラスファイルをロードするためのクラスではない**


**META-INF/services/<サービスインタフェース名> を読み取り、そこに書かれた実装クラスをロードする。**  


**loadメソッドにはclassリテラルを渡す**  
`ServiceLoader<MyService> loader = ServiceLoader.load(MyService.class);`  



🧩 全体構成（最小の SPI 例）

```
api/
 └─ MyService.java        ← サービスインタフェース（SPI）
provider/
 └─ MyServiceImpl.java    ← 実装クラス（プロバイダ）
META-INF/services/
 └─ api.MyService         ← 実装クラス名を書く
app/
 └─ Main.java             ← ServiceLoader を使う側
 ```
 
 ① サービスインタフェース（SPI）

```
package api;

public interface MyService {
    String process(String input);
}
```


② サービス実装（プロバイダ）

```
package provider;

import api.MyService;

public class MyServiceImpl implements MyService {
    @Override
    public String process(String input) {
        return "Processed: " + input;
    }
}
```

③ META-INF/services の設定（最重要）  
**META-INF/services/api.MyService というファイルを作り、実装クラスの完全修飾名を 1 行書く。**  


`provider.MyServiceImpl`  
ServiceLoader が探しに行く “登録ファイル”  




④ ServiceLoader を使う側（利用側コード）

```
package app;

import api.MyService;
import java.util.ServiceLoader;

public class Main {
    public static void main(String[] args) {
        ServiceLoader<MyService> loader = ServiceLoader.load(MyService.class);

        for (MyService service : loader) {
            System.out.println(service.process("Hello"));
        }
    }
}
```


□ServiceLoader の内部動作  

```
1.ServiceLoader.load(MyService.class) を呼ぶ

2.クラスローダーが META-INF/services/api.MyService を探す

3.ファイル内の provider.MyServiceImpl を読み取る

4.実装クラスをロード

5.インスタンス化

6.iterator() で順に取得できる
```

**SPI（サービスプロバイダ機構）を実現するための仕組み**  