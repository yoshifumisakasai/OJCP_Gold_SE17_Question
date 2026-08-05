設問2


日本で日本語を使うロケール情報を構築するコードとして、最も適切なものを選びなさい（１つ）


A. Locale locale = new Locale("JP");


B. Locale locale = new Locale("ja");


C. Locale locale = new Locale("JP", "ja");


D. Locale locale = new Locale("ja", "JP");



#ポイント

**日本（JP）で日本語（ja）を使うロケールは "ja", "JP" の組み合わせ**  
**Locale のコンストラクタは (language, country) の順**
`Locale(String language, String country)`  
