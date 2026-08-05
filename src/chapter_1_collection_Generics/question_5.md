設問5.
型パラメータにおいて型変数が取りうる型をX型のサブタイプに制限する総称型のクラスFooの宣言として正しいものを選べ（１つ）


A. class Foo<T:X> {}

B. class Foo<T super X> {}

C. class Foo<T extends X> {}

D. class Foo<T limit X> {}


#1回目
BとC迷う


#ポイント
**class Foo<T extends X> …「型パラメータ T は X のサブタイプでなければならない」**  

**? super X …「ワイルドカードが X のスーパタイプでなければならない」**  

*extends は型パラメータ宣言で使うが、super は型パラメータ宣言では使えず、ワイルドカード専用*  
