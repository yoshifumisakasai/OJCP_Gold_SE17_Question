設問21


リストで扱っているコレクションに対して、一律に処理を実行したい。
使用する関数型インタフェースとして、最も適切なものを選びなさい（１つ）


A. Function

B. Consumer


C. UnaryOperator


D. Supplier


#ポイント


**リストで扱っているコレクションに対して、一律に処理を実行したい** 
`forEach で要素に対して処理を行うという文脈`  
**Java の List.forEach(...) が受け取る関数型インタフェースは Consumer<T>**  

`void accept(T t);`  
引数：要素  
戻り値：なし  

**「処理を実行する」ことが目的（一律処理に最適）**   




A. Function  
`R apply(T t)`  
変換が目的   
「処理を実行する」より「値を返す」用途一律処理には不向き  



C. UnaryOperator  
`T apply(T t)`  
Function の特殊形（T → T の変換）  
リストの要素を変換して新しい値を返す用途→ 一律処理（副作用）には使わない  



D. Supplier  
`T get()`  
値を供給するだけ  
引数を取らない → リストの各要素を処理する用途ではない  
