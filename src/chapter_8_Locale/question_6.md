設問6

次のうち、プロパティファイルを読み込むためのコードとして、正しいものを選べ（１つ）


A. props.read("config.properties");


B. props.load("config.properties");


C. props.load(new FileInputStream("config.properties"));


D. props.get("config.properties");



#ポイント

**Properties.load() は InputStream または Reader を受け取る点**  

↓↓
`props.load(new FileInputStream("config.properties"));`  
**Java の Properties クラスでプロパティファイルを読み込む正しい方法**  



□コード例  

```
Properties props = new Properties();
props.load(new FileInputStream("config.properties"));
```

もしくは  

`props.load(new FileReader("config.properties"));`  


