設問22

java.util.stream.Collectorインタフェースに規定されているメソッドのうち、実際に行いたい処理を記述するためのものを選びなさい（１つ）


A. supplierメソッド

B. accumulatorメソッド

C. combinerメソッド

D. finisherメソッド

E. characteristicsメソッド




■Collector の 5 メソッド  


A. supplier
**中間バッファ（A 型）を 新しく作るだけ**  
**実際の処理は書かない**  

例：() -> new ArrayList<>()  
 


B. accumulator（★正解）
要素 T を中間バッファ A にどう追加するかを書く場所
Collector の“本体”
実際の処理ロジックはここに書く

例：(list, elem) -> list.add(elem)



C. combiner  
**並列処理時に 2つのバッファ A を結合するだけ**  
**実際の処理ロジックではない**  

例：(list1, list2) -> { list1.addAll(list2); return list1; }




D. finisher  
**最終的に A → R に変換するだけ**  
**実際の処理ロジックではない**  

例：list -> Collections.unmodifiableList(list)




E. characteristics
**Collector の性質（UNORDERED, CONCURRENT など）を返すだけ**
**処理ロジックではない**