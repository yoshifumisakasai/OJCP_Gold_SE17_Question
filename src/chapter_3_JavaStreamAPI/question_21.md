設問21


ストリームを扱う際に、途中経過を保持するオブジェクトを使いたい。
このような処理に適したインタフェースまたはクラスを選びなさい（１つ）


A. java.util.stream.Collector


B. java.util.stream.Stream


C. java.util.stream.StreamSupport


D. java.util.stream.Stream.Builder



#ポイント
**ストリーム処理で 途中経過（中間バッファ）を保持するオブジェクトを使いたい場合、最も適したのは Collector**  


■Collector は Stream の終端操作 collect() で使われる 収集器  

中間バッファ（途中経過の保持）

・**要素の蓄積方法**  

・**並列処理時の結合方法**  

・**最終結果への変換方法**  

などをすべて定義できる。  

*「途中経過を保持するオブジェクト」＝ 「Collectorインタフェース」の役割*  

