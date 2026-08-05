設問4


日本で日本語のロケール情報を構築するコードとして、正しいものを選べ（１つ）
なお、java.util.Localeがインポート宣言されているものとする



A. Locale locale = new Locale.Builder()
   .setLanguage("ja")
   .setRegion("JP")
   .setScript("Jpan")
   .build
   
B. Locale locale = new Builder()
   .setLanguage("ja")
   .setRegion("JP")
   .setScript("Jpan")
   .build

C. Locale locale = new Locale().new Builder()
   .setLanguage("ja")
   .setRegion("JP")
   .setScript("Jpan")
   .build

D. Locale locale = new Locale()
   .setLanguage("ja")
   .setRegion("JP")
   .setScript("Jpan")
   .build
   
   
   
#Locale locale = new Locale.Builder() … build
**Locale.Builder を正しく使ってロケールを構築**  
