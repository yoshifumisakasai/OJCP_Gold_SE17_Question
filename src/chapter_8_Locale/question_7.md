設問7

次のロケール指定で、messages_ja_JP.propertiesが存在しない場合に、次に検索されるファイルはどれか（１つ選択）？



ResourceBundle.getBundle("messages", Local.JAPAN);


A. messages.properties


B. messages_ja.properties


C. messages_JAPAN.properties


D. messages_default.properties


#ポイント

**ResourceBundle のフォールバック順序**  

1. messages_ja_JP.properties   ← 今回は「存在しない」  
2. messages_ja.properties      ← ★ 次に探す（存在すればこれが使われる）  
3. messages.properties          ← ルート（最終フォールバック）  


`「言語＋国」 → 「言語」 → 「ルート」`   