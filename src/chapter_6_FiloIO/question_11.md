設問11

カスタム・シリアライズを行うときに、シリアライズ時に呼び出されるメソッドとして、正しいものを選べ（１つ）


A. readStreamメソッド


B. readObjectメソッド


C. writeStreamメソッド


D. writeObjectメソッド




```
Java の「カスタム・シリアライズ」とは、  
自分でシリアライズ内容を制御するために writeObject / readObject を定義すること。  
```


**シリアライズ時に呼ばれるのは：**  
`private void writeObject(ObjectOutputStream out) throws IOException`  


**デシリアライズ時に呼ばれるのは：**  
`private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundExcep`    
