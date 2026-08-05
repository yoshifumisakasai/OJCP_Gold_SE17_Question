設問5

モジュール定義ファイルに定義するモジュールディレクティブのうち、リフレクションに関するものを選べ（１つ）


A. requires


B. exports



C. provides



D. uses


E. opens




#ポイント

**リフレクションに関するモジュールディレクティブは opens**  

■opens
**JPMS（Java Platform Module System）では、リフレクションで private フィールドやメソッドへアクセスするためには opens が必須**  

exports  
→ コンパイル時のアクセス（public API公開）だけ。リフレクションでは private に触れられない。  

`opens`    
**→ 実行時のリフレクションアクセスを許可する**  
**getDeclaredFields() や setAccessible(true) を使う場合に必要**  


□opens の役割まとめ  
**リフレクションでアクセスするパッケージを公開する**  

・private メンバーにもアクセス可能  

・module-info.java に書く必要がある  

・open module { ... } とすると「モジュール全体を opens」と同じ意味になる  



□1. module-info.java（opens を使う例）

```

module my.module {
    opens com.example.model;  // ← このパッケージの private にリフレクションで触れることを許可
}

```




□2. opens が必要になるクラス（private フィールド）　　


```  
package com.example.model;

public class Item {
    private String name = "apple";
    private int price = 100;
}

```


□3. リフレクションで private フィールドにアクセスするコード

```
package com.example;

import com.example.model.Item;
import java.lang.reflect.Field;

public class ReflectionSample {
    public static void main(String[] args) throws Exception {
        Item item = new Item();

        Class<?> clazz = item.getClass();

        // private フィールド name を取得
        Field nameField = clazz.getDeclaredField("name");
        nameField.setAccessible(true);  // ← opens が無いとここで IllegalAccessException
        System.out.println("name = " + nameField.get(item));

        // private フィールド price を取得
        Field priceField = clazz.getDeclaredField("price");
        priceField.setAccessible(true);
        System.out.println("price = " + priceField.get(item));
    }
}
```