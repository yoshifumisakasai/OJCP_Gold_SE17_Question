設問6

変数宣言時のジェネリクスの型パラメータで、どのような型パラメータを持つ参照であっても代入できるようにしたい。
要件を満たす変数宣言を選びなさい（１つ）


A. List<*> list;

B. List<> list;

C. List<?> list;

D. List<#> list;



#ポイント
**「どんな型パラメータでも代入できる」＝ 無制限ワイルドカード ? を使う**  
** 無制限ワイルドカード**  

「どんな型パラメータの List でも代入可能」  

List<String>  

List<Integer>  

List<Object>  

List<? extends Number>  

List<? super Number>  

