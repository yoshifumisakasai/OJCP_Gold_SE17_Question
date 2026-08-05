設問14


SPIをモジュールで実現するために、公開するインタフェースをモジュール定義ファイルで宣言するのに使用するディレクティブとして、正しいものを選べ（１つ）


A. uses


B. provides


C. opens


D. services


#ポイント


SPI（Service Provider Interface）を モジュールで利用する側が宣言するディレクティブは uses  

```
・SPI（Service Provider Interface）とは「サービスの インタフェースだけ を公開し、実装は外部のモジュールやライブラリに差し替えられる仕組み」  
・SPI = サービスのインタフェースだけを公開し、実装は後から差し替え可能にする仕組み。Java の標準的なプラグイン方式  
```


**SPI をモジュールで実現するには、以下の 2 つのディレクティブが必要になる：**  


`uses`    
**→ サービスを「利用する側」が宣言する**  

`provides … with …`    
**→ サービスを「提供する側」が宣言する** 



■SPI のモジュール構成  


**サービス定義側（API）**  

```
module api {
    exports api;
}
```

**サービス提供側（Provider）**  

```
module provider {
    requires api;
    provides api.MyService with provider.MyServiceImpl;
}
```


**サービス利用側（App）**  

```
module app {
    requires api;
    uses api.MyService;
}
```
