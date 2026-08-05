設問3


アメリカのロケール情報を構築するコードとして、正しいものを選びなさい（１つ）


A. Locale locale = Locale.EN;


B. Locale locale = Locale.US;


C. Locale locale = Locale.EN_US;


D. Locale locale = Locale.US_EN;



Locale.US は以下と同じ意味：

`new Locale("en", "US")`  

言語：英語（en）  
国：アメリカ（US）  


**Java の Locale 定数は「言語＋国」をこの形式では提供していない**

〇補足：Locale の標準定数一覧（代表）  
Locale.US（en_US）  

Locale.UK（en_GB）  

Locale.JAPAN（ja_JP）  

Locale.FRANCE（fr_FR）  

Locale.GERMANY（de_DE） 

※()内は参考の意味です!!  
※例、Java の Locale には Locale.US は存在するが、Locale.en_US という定数は存在しない  