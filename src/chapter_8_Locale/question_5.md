設問5


Localeクラスのインスタンス化の方法として、正しいものを選べ（１つ）


A. Locale locale = Locale.getLanguageTag("en-US-x-lvariant-POSIX");

B. Locale locale = Locale.forLanguageTag("en-US-x-lvariant-POSIX");

C. Locale locale = Locale.forTag("en-US-x-lvariant-POSIX");

D. Locale locale = Locale.forName("en-US-x-lvariant-POSIX");



#ポイント


`Java の Locale クラスには Language Tag（BCP 47）から Locale を生成する公式メソッドがある`  

**Locale.forLanguageTag(String)**  
